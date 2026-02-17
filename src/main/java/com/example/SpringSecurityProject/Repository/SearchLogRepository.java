package com.example.SpringSecurityProject.Repository;

import com.example.SpringSecurityProject.Entity.SearchLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SearchLogRepository extends JpaRepository<SearchLog,Long> {
}
