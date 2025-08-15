package com.aston.filter;

import com.aston.utils.CurrentHolder;
import com.aston.utils.JwtUtils;
import io.jsonwebtoken.Claims;
import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
@Slf4j
@WebFilter(urlPatterns = "/*")
public class TokenFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) servletRequest;
        HttpServletResponse response = (HttpServletResponse) servletResponse;
        //获得路劲
        String requestURI = request.getRequestURI();

        //判断是否是登录请求
        if (requestURI.contains("/login")) {
            filterChain.doFilter(request, response);
            return;
        }

        //获取token
        String token = request.getHeader("token");

        //判断是否存在
        if (token == null || token.equals("")) {
            log.info("未登录");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }

        try{

            Claims claims=JwtUtils.parseToken(token);
            Integer empId=Integer.valueOf(claims.get("id").toString());
            CurrentHolder.setCurrentId(empId);
            log.info("empId:"+empId);
        }catch(Exception e){
            log.info("非法令牌");
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        }
        //放行
        filterChain.doFilter(request, response);

        CurrentHolder.remove();

    }
}
