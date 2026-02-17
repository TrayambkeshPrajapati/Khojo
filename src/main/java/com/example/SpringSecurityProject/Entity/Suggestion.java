package com.example.SpringSecurityProject.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="suggestions")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Suggestion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String keyword;

    private Integer frequency;
}
