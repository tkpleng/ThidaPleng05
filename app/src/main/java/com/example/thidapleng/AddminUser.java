package com.example.thidapleng;

public class AddminUser extends User {
    private String role = "Addmin";

    public void deleteUser() {
        System.out.println("Deleting user...");
    }

    public void information() {
        super.information();
        System.out.println("role: " + role);
    }
}