package com.bankingapp.util;

public class GenerateAdminPassword {

    public static void main(String[] args) {
        // The password you want to hash
        String adminPassword = "admin123";
        
        // Use your utility to hash it
        String hashedPassword = PasswordUtil.hashPassword(adminPassword);
        
        // Print the result
        System.out.println("Generated Hash: " + hashedPassword);
    }
}