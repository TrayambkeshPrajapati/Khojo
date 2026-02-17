package com.example.SpringSecurityProject.Repository;

import com.example.SpringSecurityProject.Entity.Suggestion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SuggestionRepository extends JpaRepository<Suggestion,Long> {
}
