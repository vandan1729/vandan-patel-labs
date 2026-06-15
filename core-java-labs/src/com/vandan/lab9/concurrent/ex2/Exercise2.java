package com.vandan.lab9.concurrent.ex2;

public class Exercise2 {

    public static boolean validateJobseekerName(String username) {
        if (username == null) {
            return false;
        }
        
        String suffix = "_job";
        if (!username.endsWith(suffix)) {
            return false;
        }
        
        String prefix = username.substring(0, username.length() - suffix.length());
        return prefix.length() >= 8;
    }

    public static void main(String[] args) {
        // Exercise 2: Validate jobseeker username
        // Username always ends with _job and at least 8 characters to the left of _job.
        
        String[] testUsernames = {
            "johndoe123_job",  // Valid (10 chars + _job)
            "johndoe_job",     // Invalid (7 chars + _job)
            "superadmin_job",  // Valid (10 chars + _job)
            "admin_test_job",  // Valid (10 chars + _job)
            "no_job_suffix",   // Invalid
            null               // Invalid
        };
        
        System.out.println("--- Jobseeker Username Validation ---");
        for (String username : testUsernames) {
            boolean isValid = validateJobseekerName(username);
            System.out.printf("Username: %-18s | Valid: %b%n", username, isValid);
        }
    }
}
