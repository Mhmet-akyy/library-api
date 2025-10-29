package com.example.library.model.dto.borrowing;

import lombok.*;
import java.time.LocalDate;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class BorrowingUpdateRequest {
    private LocalDate dueDate;
    private LocalDate returnDate;
}
