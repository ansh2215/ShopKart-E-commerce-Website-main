package com.springspartans.shopkart.service;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordTest {
  public static void main(String[] args) {
    String rawPassword = "admin123";

    BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();
    String hashedPassword = encoder.encode(rawPassword);

    System.out.println("BCrypt hash for admin123: " + hashedPassword);
    System.out.println("Match test: " + encoder.matches(rawPassword, hashedPassword));
  }
}
