package com.vandan.lab9.ex3;

public class Exercise3 {
    public static void main(String[] args) {
        java.util.function.BiPredicate<String, String> validator = (user, pass) -> {
            if (user == null || pass == null)
                return false;
            return user.equals("test_user") && pass.equals("P@ssw0rd");
        };

        System.out.println("valid: " + validator.test("test_user", "P@ssw0rd"));
    }
}
