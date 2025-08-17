package com.example.ecommerce.security;

import com.example.ecommerce.entity.User;
import com.example.ecommerce.service.UserService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

/**
 * Reads header X-Auth-Token and if valid attaches User as "loggedUser" request attribute.
 * Doesn't enforce access; controllers should check loggedUser when needed.
 */
@Component
public class AuthInterceptor implements HandlerInterceptor {

    @Autowired
    private UserService userService;

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        String token = request.getHeader("X-Auth-Token");
        if (token != null && !token.isBlank()) {
            User u = userService.findByToken(token);
            if (u != null) {
                request.setAttribute("loggedUser", u);
            }
        }
        return true; // allow request; controllers will require login where necessary
    }
}
