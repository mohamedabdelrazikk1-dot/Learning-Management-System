package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.properties.jwt;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;

@Service
public class JwtService {

    private final SecretKey secretKey;
    private final jwt jwtProperties;
    public JwtService( jwt jwtProperties) {
      this.jwtProperties = jwtProperties;
      this.secretKey=Keys.hmacShaKeyFor(Decoders.BASE64.decode(jwtProperties.getSecretKey()));
    }

    public String generateToken(UserDetails userDetails) {
        List<String> authorities = userDetails.getAuthorities()
                .stream().map(GrantedAuthority::getAuthority)
                .toList();

               return
                       Jwts.builder().
                               claim("authorities" , authorities)
                               .subject(userDetails.getUsername())
                               .issuer("LMS_App")
                               .issuedAt(new Date())
                               .expiration(new Date(jwtProperties.getExpirationMs()+System.currentTimeMillis()))
                               .signWith(secretKey).compact();


    }

    public String getIssuer() {
        return jwtProperties.getIssuer();
    }


    public long getExpireAt() {
        return jwtProperties.getExpirationMs();
    }

    public String extractEmail(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token).
                getPayload().
                getSubject()
                ;
    }
}
