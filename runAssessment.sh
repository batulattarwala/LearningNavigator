#!/bin/bash

FE_PORT=8081
SPRING_LOG="gradle_output.log"
MAX_WAIT_SECONDS=120

# Function to check if port is available (Windows netstat)
is_port_available() {
    ! netstat -ano | grep LISTENING | grep -q ":$1"
}

# Function to wait for Spring Boot to be ready (Windows netstat)
wait_for_spring_boot() {
    local attempt=0
    echo "Waiting for Spring Boot to start..."
    while ! netstat -ano | grep LISTENING | grep -q ":$FE_PORT"; do
        if [ $attempt -ge $MAX_WAIT_SECONDS ]; then
            echo "Timeout waiting for Spring Boot to start"
            return 1
        fi
        if ! ps -p $SPRING_PID > /dev/null; then
            echo "Spring Boot process died unexpectedly"
            echo "Last few lines of log:"
            tail -n 20 "$SPRING_LOG"
            return 1
        fi
        if (( attempt % 5 == 0 )); then
            echo -n "Still waiting... ($attempt/$MAX_WAIT_SECONDS seconds)"
        fi
        echo -n "."
        sleep 1
        ((attempt++))
    done
    echo -e "\nSpring Boot is ready!"
    return 0
}

# Cleanup function
cleanup() {
    echo "Cleaning up..."

    # Kill Spring Boot if running
    if [[ -n "$SPRING_PID" ]] && ps -p $SPRING_PID > /dev/null; then
        kill $SPRING_PID 2>/dev/null || true
    fi

    # Kill any process on the frontend port (Windows)
    for pid in $(netstat -ano | grep LISTENING | grep ":$FE_PORT" | awk '{print $5}' | sort | uniq); do
        taskkill //PID $pid //F 2>/dev/null || true
    done

    # Stop Gradle daemon
    ./gradlew --stop 2>/dev/null || true

    # Remove log file
    rm -f "$SPRING_LOG"
}

trap cleanup EXIT

cleanup
sleep 2

if ! is_port_available $FE_PORT; then
    echo "Port $FE_PORT is already in use"
    exit 1
fi

echo "Starting Spring Boot..."
./gradlew bootRun > "$SPRING_LOG" 2>&1 &
SPRING_PID=$!
export SPRING_PID

if ! wait_for_spring_boot; then
    echo "Failed to start Spring Boot"
    exit 1
fi

cd assessment || exit 1
python tests.py
TEST_EXIT_CODE=$?
exit $TEST_EXIT_CODE