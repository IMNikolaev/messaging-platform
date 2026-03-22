package com.example.messaging_platform.common.dto;

import lombok.Builder;
import lombok.Data;

import java.util.Map;
@Data
@Builder
public class ErrorResponse {

    private String code;
    private String message;
    private Map<String, String> errors;
}