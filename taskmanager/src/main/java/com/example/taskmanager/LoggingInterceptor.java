package com.example.taskmanager;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import java.time.LocalDateTime;

@Component
public class LoggingInterceptor implements HandlerInterceptor {

    private static final Logger logger = LoggerFactory.getLogger(LoggingInterceptor.class);

    // Runs before the controller handles the request
    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        request.setAttribute("startTime", System.currentTimeMillis());
        logger.info("[REQUEST]  {} {} — timestamp: {}",
                request.getMethod(),
                request.getRequestURI(),
                LocalDateTime.now());
        return true; // continue processing
    }

    // Runs after the controller returns a response
    @Override
    public void postHandle(HttpServletRequest request,
                           HttpServletResponse response,
                           Object handler,
                           ModelAndView modelAndView) throws Exception {

        long startTime = (Long) request.getAttribute("startTime");
        long duration = System.currentTimeMillis() - startTime;
        int status = response.getStatus();

        if (status >= 400) {
            logger.warn("[RESPONSE] {} {} — status: {} — duration: {}ms ⚠️ ERROR",
                    request.getMethod(),
                    request.getRequestURI(),
                    status,
                    duration);
        } else {
            logger.info("[RESPONSE] {} {} — status: {} — duration: {}ms ✓",
                    request.getMethod(),
                    request.getRequestURI(),
                    status,
                    duration);
        }
    }
}
