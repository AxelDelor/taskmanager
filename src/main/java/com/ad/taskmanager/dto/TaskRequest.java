package com.ad.taskmanager.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TaskRequest(
        @NotBlank(message = "The task must have a title")
        @Size(min = 3, max = 100, message = "The title must be comprised between 3 and 100 characters.")
        String title,

        String description
) {
}
