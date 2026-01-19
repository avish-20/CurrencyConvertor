package com.avish.CurrencyConvertor.Exceptions;

public class DownstreamServiceException extends RuntimeException{
    public DownstreamServiceException(String message) {
        super(message);
    }
}
