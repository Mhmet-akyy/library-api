package com.example.library.controller;

import com.example.library.model.dto.borrowing.*;
import com.example.library.service.BookBorrowingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

@RestController @RequestMapping("/api/v1/borrowings") @RequiredArgsConstructor
public class BookBorrowingController {
    private final BookBorrowingService service;

    @PostMapping
    public ResponseEntity<BorrowingResponse> create(@Valid @RequestBody BorrowingCreateRequest req){
        BorrowingResponse res = service.create(req);
        return ResponseEntity.status(HttpStatus.CREATED).body(res);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BorrowingResponse> update(@PathVariable Long id,
                                                    @RequestBody BorrowingUpdateRequest req){
        BorrowingResponse res = service.update(id, req);
        return ResponseEntity.ok(res);
    }
}
