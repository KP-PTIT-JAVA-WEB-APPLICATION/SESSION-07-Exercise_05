package com.ptit.exercise_05.config;

import jakarta.servlet.MultipartConfigElement;
import jakarta.servlet.ServletRegistration;
import org.jspecify.annotations.Nullable;
import org.springframework.web.servlet.support.AbstractAnnotationConfigDispatcherServletInitializer;

public class AppInitializer extends AbstractAnnotationConfigDispatcherServletInitializer {
    @Override
    protected Class<?> @Nullable [] getRootConfigClasses() {
        return null;
    }

    @Override
    protected Class<?> @Nullable [] getServletConfigClasses() {
        return new Class[]{WebConfig.class};
    }

    @Override
    protected String[] getServletMappings() {
        return new String[]{"/"};
    }

    @Override
    protected void customizeRegistration(ServletRegistration.Dynamic registration) {
        // Cấu hình upload file: Max file 10MB, Max request 15MB
        long maxFileSize = 10 * 1024 * 1024;     // 10MB
        long maxRequestSize = 15 * 1024 * 1024;  // 15MB
        int fileSizeThreshold = 0;

        MultipartConfigElement multipartConfig = new MultipartConfigElement(
                "", maxFileSize, maxRequestSize, fileSizeThreshold
        );

        registration.setMultipartConfig(multipartConfig);
    }
}
