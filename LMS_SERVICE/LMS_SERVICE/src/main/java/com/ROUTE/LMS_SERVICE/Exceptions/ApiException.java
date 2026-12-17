package com.ROUTE.LMS_SERVICE.Exceptions;


import org.springframework.http.HttpStatus;
public class ApiException extends RuntimeException {
    private final HttpStatus httpStatus;
    private final String code;
    public ApiException(String message, HttpStatus httpStatus,String code) {
        super(message);
        this.httpStatus = httpStatus;
        this.code = code;
    }
    public HttpStatus getHttpStatus() {
        return httpStatus;
    }
    public String getCode() {
        return code;
    }


}
