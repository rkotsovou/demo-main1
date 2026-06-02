package com.example.demo;

//Δημιουργούμε exception για λάθος registration number
public class InvalidRegNumException extends RuntimeException{
    public InvalidRegNumException(String message) {
        super(message);
    }
}
