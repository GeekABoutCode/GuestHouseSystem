package com.ghm.guesthousemanagementsystem.dto;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AmenityCreateDto {
    private String name;
    private String description;
    private String iconUrl;
    private Boolean isActive;
}
