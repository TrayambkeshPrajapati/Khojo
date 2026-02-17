package com.example.SpringSecurityProject.Service;

import com.example.SpringSecurityProject.Entity.DataEntity;
import com.example.SpringSecurityProject.Repository.DataRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DataRepository dataRepository;

    public List<DataEntity> findAll() {
        return dataRepository.findAll();
    }

    public DataEntity save(DataEntity doc) {
        doc.setCreatedAt(System.currentTimeMillis());
        return dataRepository.save(doc);
    }

    public void delete(Long id) {
        if (!dataRepository.existsById(id)) {
            throw new RuntimeException("Document not found with id: " + id);
        }
        dataRepository.deleteById(id);
    }
}
