package com.example.SpringSecurityProject.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="documents")
@Data
@Builder
@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class DataEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length = 10000)
    private String content;
    private String url;
    private String keywords;
    private Long createdAt;
    private Integer score;
}
