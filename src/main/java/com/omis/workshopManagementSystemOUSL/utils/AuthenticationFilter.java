//package com.omis.workshopManagementSystemOUSL.utils;
//
//import jakarta.servlet.FilterChain;
//import jakarta.servlet.ServletException;
//import jakarta.servlet.http.HttpServletRequest;
//import jakarta.servlet.http.HttpServletResponse;
//import org.springframework.stereotype.Component;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import java.io.IOException;
//
//
//@Component
//public class AuthenticationFilter extends OncePerRequestFilter {
//
//    //https://stackoverflow.com/questions/44111074/spring-security-using-http-headers
//    //https://www.baeldung.com/spring-onceperrequestfilter
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
//                                    FilterChain filterChain) throws ServletException, IOException {
//        String username = request.getHeader("username");
////        if(username==null){
////            throw  new RuntimeException("User not found!");
////        }
//        logger.info("user " + username +" access to "+ request.getServletPath() + " from "+ request.toString());
//        AuthContextHolder.setAuthenticatedUser(username);
//        filterChain.doFilter(request, response);
//    }
//
//    @Override
//    protected boolean shouldNotFilterAsyncDispatch() {
//        return false;
//    }
//
//    @Override
//    protected boolean shouldNotFilterErrorDispatch() {
//        return false;
//    }
//}