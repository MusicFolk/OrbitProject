package com.teamorbit.orbit.dto.response;

import com.teamorbit.orbit.model.enums.RsvpStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

// Backs the organizer-only "view event's attendee list" requirement (slide 4)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AttendeeResponse {
    private Long userId;
    private String fullName;
    private String email;
    private RsvpStatus status;
}
