package com.ad.taskmanager.dto;

import com.ad.taskmanager.model.Status;
import jakarta.validation.constraints.NotNull;

public record StatusRequest(
        @NotNull(message = "The status can not be null")
        Status status
) {
}
