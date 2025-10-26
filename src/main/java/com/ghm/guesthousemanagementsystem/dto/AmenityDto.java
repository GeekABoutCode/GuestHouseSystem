package com.ghm.guesthousemanagementsystem.dto;

import lombok.*;

import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AmenityDto {
    private UUID id;
    private String name;
    private String description;
    private String iconUrl;// no need iconUrl
    private Boolean isActive;
}
