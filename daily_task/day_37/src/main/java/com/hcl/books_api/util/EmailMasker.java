package com.hcl.books_api.util;

public final class EmailMasker {

    private EmailMasker() {
        // Utility class
    }

    public static String mask(String email) {
        if (email == null || email.isBlank()) {
            return email;
        }

        int atIndex = email.indexOf('@');
        if (atIndex <= 0 || atIndex == email.length() - 1) {
            return "***";
        }

        String localPart = email.substring(0, atIndex);
        String domainPart = email.substring(atIndex);

        if (localPart.length() == 1) {
            return "*" + domainPart;
        }

        return localPart.charAt(0)
                + "*".repeat(localPart.length() - 1)
                + domainPart;
    }
}
