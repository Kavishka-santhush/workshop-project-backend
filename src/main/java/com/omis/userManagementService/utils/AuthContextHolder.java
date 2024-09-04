package com.omis.userManagementService.utils;

public class AuthContextHolder {
    private static final ThreadLocal<String> authenticatedUserHolder = new ThreadLocal<>();

    public static void setAuthenticatedUser(String username) {
        authenticatedUserHolder.set(username);
    }

    public static String getAuthenticatedUser() {
        return authenticatedUserHolder.get();
    }
}
