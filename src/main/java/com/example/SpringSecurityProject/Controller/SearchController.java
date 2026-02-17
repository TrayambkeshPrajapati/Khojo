package com.example.SpringSecurityProject.Controller;

import com.example.SpringSecurityProject.Entity.DataEntity;
import com.example.SpringSecurityProject.Service.SearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class SearchController {
    private final SearchService searchService;
    @GetMapping("/search")
    public ResponseEntity<List<DataEntity>> search(@RequestParam String query){
        return ResponseEntity.ok(searchService.search(query));
    }
}
