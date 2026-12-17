package com.ROUTE.LMS_SERVICE.DTOs;

public record FieldErrorResponse(
        String field,
        String message
) {}