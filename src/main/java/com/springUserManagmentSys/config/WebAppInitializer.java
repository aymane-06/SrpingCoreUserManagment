package com.springUserManagmentSys.config;

import com.springUserManagmentSys.config.AppConfig;
import com.springUserManagmentSys.config.PersistenceConfig;
import com.springUserManagmentSys.config.WebConfig;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class WebAppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {

    // Root application context (core + persistence beans)
    @Override
    protected Class<?>[] getRootConfigClasses() {
        return new Class[] { AppConfig.class, PersistenceConfig.class };
    }

    // DispatcherServlet application context (MVC beans)
    @Override
    protected Class<?>[] getServletConfigClasses() {
        return new Class[] { WebConfig.class };
    }

    // Map DispatcherServlet to handle all requests
    @Override
    protected String[] getServletMappings() {
        return new String[] { "/" };
    }
}