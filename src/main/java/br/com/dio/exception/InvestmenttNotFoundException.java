package br.com.dio.exception;

public class InvestmenttNotFoundException extends RuntimeException {
    public InvestmenttNotFoundException(String message) {
        super(message);
    }
}
