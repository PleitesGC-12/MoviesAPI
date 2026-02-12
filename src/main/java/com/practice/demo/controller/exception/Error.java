package com.practice.demo.controller.exception;

public record Error(
        String type,
        String message
) {
}
