package com.example.SpringSecurityProject.Controller;

import com.example.SpringSecurityProject.Entity.DataEntity;
import com.example.SpringSecurityProject.Service.DocumentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class DocumentController {
    private final DocumentService documentService;
    @PostMapping("/document")
    public ResponseEntity<DataEntity> add(@RequestBody DataEntity doc){
        return ResponseEntity.ok(documentService.save(doc));
    }

    @GetMapping("/document")
    public ResponseEntity<List<DataEntity>> all(){
        return ResponseEntity.ok(documentService.findAll());
    }

    @DeleteMapping("/document/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id){
        documentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
