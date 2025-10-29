package com.example.library.controller;

import com.example.library.model.dto.publisher.*;
import com.example.library.service.PublisherService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController @RequestMapping("/api/v1/publishers") @RequiredArgsConstructor
public class PublisherController {
    private final PublisherService service;

    @GetMapping
    public ResponseEntity<List<PublisherResponse>> list(){
        return ResponseEntity.ok(service.list());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PublisherDetailResponse> detail(@PathVariable Long id){
        return ResponseEntity.ok(service.detail(id));
    }
}
