package com.springUserManagmentSys.Utils;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

public class PasswordUtils {

    private static final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public static String hashPassword(String plainPassword) {
        return encoder.encode(plainPassword);
    }

    public static boolean matchPassword(String plainPassword, String hashedPassword) {
        return encoder.matches(plainPassword, hashedPassword);
    }

    public static void main(String[] args) {
        String password = "mySecret123";
        String hashed = hashPassword(password);
        System.out.println("Hashed password: " + hashed);

        boolean isMatch = matchPassword("mySecret123", hashed);
        System.out.println("Password match? " + isMatch);
    }
}

