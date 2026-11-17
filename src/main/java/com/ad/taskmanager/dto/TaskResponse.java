package com.ad.taskmanager.dto;

import com.ad.taskmanager.model.Status;

import java.time.LocalDate;

public record TaskResponse(Long id, String title, String description, Status status,
                           LocalDate creationDate) {
}
