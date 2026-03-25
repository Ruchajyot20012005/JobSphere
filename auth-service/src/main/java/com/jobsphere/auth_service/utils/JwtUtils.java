package com.jobsphere.auth_service.utils;

import com.jobsphere.auth_service.entity.Users;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Date;

@Component
// This utility generates JWT tokens by embedding user identity and role as claims,
// setting issue and expiry times, and signing the token using an HMAC secret key
// for secure authentication.
public class JwtUtils {

    @Value("${jwt.secret}")
    private String secret;

    @Value("${jwt.expiry}")
    private long expiry;

//    Returns a signed JWT string (Token)
//    Gateway validates this token
//    Auth never validates its own token
    public String generateToken(Users user){

        Instant now = Instant.now();

        return Jwts.builder()

//                sub claim Usually user identifier (ID / username / email)
//                Used later to identify the user
                .setSubject(user.getId())

//                Adds extra information inside token: email, role
//                These claims are later used by: API Gateway, Authorization checks
                .claim("email", user.getEmail())
                .claim("role", user.getRole())

//                iat → token creation time
//                exp → token expiration time
//                Prevents replay attacks and forces re-login after expiry
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(now.plusMillis(expiry)))

//                Uses HMAC SHA signing
//                Secret key must be at least 256 bits (32 chars)
//                Short secrets will throw runtime errors.
                .signWith(Keys.hmacShaKeyFor(Decoders.BASE64.decode(secret)))

//                Converts JWT builder to final string
//                This string is returned to client
                .compact();
    }

}
