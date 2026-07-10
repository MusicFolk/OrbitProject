package com.teamorbit.orbit.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventResponse {
    private Long id;
    private String title;
    private String description;
    private String location;
    private String city;
    private LocalDateTime dateTime;
    private Integer capacity;
    private String category;
    private String organizerName;
}
