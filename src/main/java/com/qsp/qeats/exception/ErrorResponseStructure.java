package com.qsp.qeats.exception;
import lombok.*;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ErrorResponseStructure {
    private int statusCode;
    private String errorMessage;
    private LocalDateTime timestamp;
}