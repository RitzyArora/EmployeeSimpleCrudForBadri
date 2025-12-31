package com.example.OrderService.Filter;


import jakarta.servlet.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;
@Component
public class CorrelationalIdFilter implements Filter {
    private static final Logger logger= LoggerFactory.getLogger(CorrelationalIdFilter.class);

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        String traceId= UUID.randomUUID().toString();
        MDC.put("traceId",traceId);
        logger.debug("Generated TraceId={}",traceId);
        try
        {
            filterChain.doFilter(servletRequest,servletResponse);
        }
        finally{
            MDC.clear();
        }
    }
}
