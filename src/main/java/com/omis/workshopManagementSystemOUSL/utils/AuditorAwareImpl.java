//package com.omis.workshopManagementSystemOUSL.utils;
//
//import org.springframework.data.domain.AuditorAware;
//
//import java.util.Optional;
//
//public class AuditorAwareImpl implements AuditorAware<String> {
//    @Override
//    public Optional<String> getCurrentAuditor() {
//        String authenticatedUser = AuthContextHolder.getAuthenticatedUser();
//        return Optional.ofNullable(authenticatedUser);
//    }
//}
