package com.example.SpringSecurityProject.Controller;

import com.example.SpringSecurityProject.Service.SuggestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class SuggestionController {
    private final SuggestionService suggestionService;
    @GetMapping("/suggestion")
    public ResponseEntity<List<String>> suggest(@RequestParam String prefix){
        return ResponseEntity.ok(suggestionService.get(prefix));
    }
}
