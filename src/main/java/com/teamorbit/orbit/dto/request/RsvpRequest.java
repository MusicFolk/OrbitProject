package com.teamorbit.orbit.dto.request;

import com.teamorbit.orbit.model.enums.RsvpStatus;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class RsvpRequest {
    @NotNull
    private RsvpStatus status;
}
