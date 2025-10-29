package com.example.library.model.dto.category;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CategoryRequest {
    @NotBlank @Size(min=2, max=64)
    private String name;
}
