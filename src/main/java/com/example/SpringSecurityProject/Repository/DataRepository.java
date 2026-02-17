package com.example.SpringSecurityProject.Repository;

import com.example.SpringSecurityProject.Entity.DataEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DataRepository extends JpaRepository<DataEntity,Long> {
}
