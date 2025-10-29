package com.example.library.model.dto.publisher;

import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class PublisherDetailResponse {
    private Long id;
    private String name;
    private String country;
    private String city;
    private String district;
    private String line;
}
