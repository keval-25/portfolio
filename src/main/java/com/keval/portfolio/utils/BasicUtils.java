package com.keval.portfolio.utils;

import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

@Component
public class BasicUtils {

    public String decodeEmail(String encodedEmail){

        return new String(Base64.getDecoder().decode(encodedEmail), StandardCharsets.UTF_8);
    }

    public String encodeEmail(String email){

        return new String(Base64.getEncoder().encode(email.getBytes(StandardCharsets.UTF_8)));
    }

    public String decodeEmn(String encodedEmn){

        return new String(Base64.getDecoder().decode(encodedEmn), StandardCharsets.UTF_8);
    }

}
