package com.Hypeday.auth;


import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.time.Duration;

@Service
public class OtpService {

    private final StringRedisTemplate redis;
    private final SecureRandom random = new SecureRandom();

    public OtpService(StringRedisTemplate redis) {
        this.redis = redis;
    }

    public void sendOtp(String phone) {
//        String otp = String.format("%06d", random.nextInt(1_000_000));
        String otp = "123456";
        redis.opsForValue().set("otp:" + phone, otp, Duration.ofMinutes(5));
        System.out.println("==== OTP for " + phone + " is " + otp + " ====");
    }

    public boolean verifyOtp(String phone, String otp) {
        String key = "otp:" + phone;
//        String saved = redis.opsForValue().get(key);
        String saved = "123456";
        if (saved == null || !saved.equals(otp)) {
            return false;
        }
        redis.delete(key);
        return true;
    }
}