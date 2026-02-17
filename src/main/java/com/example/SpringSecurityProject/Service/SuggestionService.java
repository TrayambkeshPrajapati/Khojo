package com.example.SpringSecurityProject.Service;

import com.example.SpringSecurityProject.Entity.Suggestion;
import com.example.SpringSecurityProject.Repository.SuggestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SuggestionService {

    private final SuggestionRepository suggestionRepository;

    public List<String> get(String prefix) {

        String p = prefix.toLowerCase().trim();

        return suggestionRepository.findAll()
                .stream()
                .filter(s -> s.getKeyword() != null &&
                        s.getKeyword().toLowerCase().startsWith(p))
                .sorted((a, b) -> b.getFrequency().compareTo(a.getFrequency()))
                .map(Suggestion::getKeyword)
                .limit(10)
                .toList();
    }
}
