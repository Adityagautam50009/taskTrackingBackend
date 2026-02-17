package com.aditya.tasks.domain.dto;

public record ErrorResponse(
        Integer status,
        String message,
        String detail
) {
}
