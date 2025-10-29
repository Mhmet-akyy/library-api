package com.example.library.model.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity @Table(name="categories")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Category {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable=false, unique=true)
    private String name;

    @OneToMany(mappedBy = "category", cascade = CascadeType.NONE, orphanRemoval = false)
    private List<Book> books = new ArrayList<>();
}
