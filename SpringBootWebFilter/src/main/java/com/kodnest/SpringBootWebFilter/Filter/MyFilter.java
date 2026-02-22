package com.kodnest.SpringBootWebFilter.Filter;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;

import java.io.IOException;

@WebFilter("/")
public class MyFilter implements Filter {

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain)
            throws IOException, ServletException {
        System.out.println("Filter: Request received(Before Controller)");

        filterChain.doFilter(servletRequest, servletResponse);

        System.out.println("Filter: Response sent(After Controller)");
    }
}
