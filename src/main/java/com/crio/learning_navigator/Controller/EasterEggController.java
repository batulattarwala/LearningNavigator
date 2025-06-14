package com.crio.learning_navigator.Controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/easter-egg")
public class EasterEggController {
    @GetMapping("/hidden-feature/{number}")
    public ResponseEntity<Map<String, String>> getNumberFact(@PathVariable int number) {
        String fact = generateNumberFact(number);
        return ResponseEntity.ok(Map.of(
            "message", "Great! You have found the hidden number fact ",
            "response", fact
        ));
    }

    // Simple fact generator (customize as needed)
    private String generateNumberFact(int number) {
        if (number == 0) return "Zero is the only number that is neither positive nor negative.";
        if (number == 1) return "One is the only number that is neither prime nor composite.";
        if (number == 2) return "2 is the only even prime number.";
        if (number % 2 == 0) return number + " is an even number.";
        return number + " is an odd number.";
    }
    
}
