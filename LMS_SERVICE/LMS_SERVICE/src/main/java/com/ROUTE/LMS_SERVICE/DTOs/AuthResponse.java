package com.ROUTE.LMS_SERVICE.DTOs;

public record AuthResponse(

        String token ,
        String issuer,
        long expireAt

) {}