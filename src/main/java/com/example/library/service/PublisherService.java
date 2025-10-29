package com.example.library.service;

import com.example.library.exception.NotFoundException;
import com.example.library.model.dto.publisher.*;
import com.example.library.model.entity.Publisher;
import com.example.library.repository.PublisherRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.*;

@Service @RequiredArgsConstructor
public class PublisherService {
    private final PublisherRepository repository;

    public List<PublisherResponse> list(){
        List<Publisher> publishers = repository.findAll();
        return publishers.stream().map(p -> PublisherResponse.builder()
                .id(p.getId())
                .name(p.getName())
                .build()).toList();
    }

    public PublisherDetailResponse detail(Long id){
        Publisher p = repository.findById(id)
                .orElseThrow(() -> new NotFoundException("Yayınevi bulunamadı: " + id));
        return PublisherDetailResponse.builder()
                .id(p.getId()).name(p.getName())
                .country(p.getAddress() != null ? p.getAddress().getCountry() : null)
                .city(p.getAddress() != null ? p.getAddress().getCity() : null)
                .district(p.getAddress() != null ? p.getAddress().getDistrict() : null)
                .line(p.getAddress() != null ? p.getAddress().getLine() : null)
                .build();
    }
}
