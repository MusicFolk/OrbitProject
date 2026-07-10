package com.teamorbit.orbit.dto.request;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.time.LocalDateTime;

// Fields per slide 6: title, description, location, date/time, capacity, category
@Data
public class EventRequest {
    @NotBlank
    private String title;

    private String description;

    @NotBlank
    private String location;

    @NotBlank
    private String city;

    @NotNull @Future
    private LocalDateTime dateTime;

    @NotNull @Positive
    private Integer capacity;

    @NotNull
    private Long categoryId;
}
