package com.example.demo.exception;

public class EmailConflictException extends RuntimeException {
    public EmailConflictException(String mensagem) {
        super(mensagem);
    }
}