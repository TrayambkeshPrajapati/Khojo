package com.example.SpringSecurityProject.Service;

import com.example.SpringSecurityProject.Entity.DataEntity;
import com.example.SpringSecurityProject.Entity.SearchLog;
import com.example.SpringSecurityProject.Repository.DataRepository;
import com.example.SpringSecurityProject.Repository.SearchLogRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
public class SearchService {

    private final DataRepository dataRepository;
    private final SearchLogRepository searchLogRepository;

    public List<DataEntity> search(String query) {

        String q = query.toLowerCase().trim();

        List<DataEntity> results = dataRepository.findAll()
                .stream()
                .peek(doc -> doc.setScore(calculateScore(doc, q)))
                .filter(doc -> doc.getScore() > 0)
                .sorted(Comparator.comparingInt(DataEntity::getScore).reversed())
                .toList();

        logSearch(query);

        return results;
    }

    private int calculateScore(DataEntity doc, String q) {
        int score = 0;

        if (doc.getTitle() != null && doc.getTitle().toLowerCase().contains(q))
            score += 5;

        if (doc.getKeywords() != null && doc.getKeywords().toLowerCase().contains(q))
            score += 3;

        if (doc.getContent() != null && doc.getContent().toLowerCase().contains(q))
            score += 1;

        return score;
    }

    private void logSearch(String query) {
        SearchLog log = SearchLog.builder()
                .query(query)
                .timestamp(System.currentTimeMillis())
                .build();

        searchLogRepository.save(log);
    }
}
