package com.example.infrastructure.exception;

import com.example.lib.exception.GlobalExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class AppExceptionHandler extends GlobalExceptionHandler {
}
