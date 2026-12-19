package com.ROUTE.LMS_SERVICE.properties;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Setter
@Getter
@ConfigurationProperties(prefix = "jwt")
@Component
public class jwt {
    String secretKey;
    String issuer;
    long expirationMs;
}
