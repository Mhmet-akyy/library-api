package com.example.library.model.dto.borrowing;

import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BorrowingCreateRequest {
    @NotNull
    private Long bookId;
    @NotNull
    private Long memberId;
    @NotNull
    private LocalDate dueDate;
}
