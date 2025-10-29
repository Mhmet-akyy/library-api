package com.example.library.model.dto.book;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;
import java.util.Set;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BookRequest {
    @NotBlank
    private String title;
    private String isbn;
    private LocalDate publishDate;
    @NotNull
    private Long categoryId;
    @NotNull
    private Long publisherId;
    @NotEmpty
    private Set<Long> authorIds;
    @NotNull @Min(0)
    private Integer stock;
}
