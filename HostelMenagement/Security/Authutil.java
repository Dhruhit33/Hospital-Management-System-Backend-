package com.example.me.HostelMenagement.Security;

import com.example.me.HostelMenagement.entity.User;
import com.example.me.HostelMenagement.entity.type.AuthProviderType;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.Security;
import java.util.Date;

@Component
@Slf4j
public class Authutil {
    @Value("${jwt.secrateKey}")
    private String jwtSecrateKey;
//    private String jwt;
    //convert secrate key to used make tokan
    private SecretKey getSecretKey(){
        return Keys.hmacShaKeyFor(jwtSecrateKey.getBytes(StandardCharsets.UTF_8));
    }

    public String genrateAccesssTokan(User user){
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("userId", user.getId().toString())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 10))
                .signWith(getSecretKey(),SignatureAlgorithm.HS256)
                .compact();
    }


    public String getUsernameFromTokan(String token) {
        Claims claims = Jwts.parser()
                .verifyWith(getSecretKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
        return claims.getSubject();
    }


    public AuthProviderType getProviderTypeFromRegistrationId(String registrationId) {

        return switch (registrationId.toLowerCase()) {
            case "google" -> AuthProviderType.GOOGLE;
            case "github" -> AuthProviderType.GITHUB;
            case "facebook" -> AuthProviderType.FACEBOOK;
            default -> throw new IllegalArgumentException("Unsupported OAuth2 provider: " + registrationId);
        };
    }

    public String determineProviderIdFromOAuth2User(OAuth2User oAuth2User,String registrationId) {
        String providerId = switch (registrationId.toLowerCase()){
            case "google" -> oAuth2User.getAttribute("sub");
            case "github" -> oAuth2User.getAttribute("id").toString();

            default -> {
                log.error("Unsupported OAuth2 provider: " + registrationId);
                throw new IllegalArgumentException("Unsupported OAuth2 provider: " + registrationId);
            }
        };
        if(providerId == null || providerId.isBlank()){
            log.error("Provider Id is blank of provider id: " + registrationId);
            throw new IllegalArgumentException("Provider Id is blank of provider id: " + registrationId);
        }
        return providerId;
    }

    public String detrmineUsernameFromOAuth2User(OAuth2User oAuth2User,String registrationId, String providerId) {
        String email = oAuth2User.getAttribute("email");
        if(email != null || !email.isBlank()){
            return email;
        }

        return switch (registrationId.toLowerCase()){
            case "google" -> oAuth2User.getAttribute("sub");
            case "github" -> oAuth2User.getAttribute("login");

            default -> providerId;
        };

    }
}
