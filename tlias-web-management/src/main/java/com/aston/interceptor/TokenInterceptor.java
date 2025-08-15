package com.aston.interceptor;

import com.aston.utils.JwtUtils;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
@Slf4j
public class TokenInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        //获得路劲
        String requestURI = request.getRequestURI();

        //判断是否是登录请求
        if (requestURI.contains("/login")) {
            return true;
        }

        //获取token
        String token = request.getHeader("token");

        //判断是否存在
        if (token == null || token.equals("")) {
            log.info("未登录");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        try{
            JwtUtils.parseToken(token);
        }catch(Exception e){
            log.info("非法令牌");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return false;
        }

        return true;
    }
}
