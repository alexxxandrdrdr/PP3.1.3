package com.example.demo.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.View;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.ViewResolverRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.view.BeanNameViewResolver;
import org.springframework.web.servlet.view.json.MappingJackson2JsonView;

import java.util.Locale;

@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Bean
    public ViewResolver jsonViewResolver() {
        MappingJackson2JsonView jsonView = new MappingJackson2JsonView();
        jsonView.setExtractValueFromSingleKeyModel(true);
        return new BeanNameViewResolver() {
            @Override
            public View resolveViewName(String viewName, Locale locale) {
                if ("jsonView".equals(viewName)) {
                    return jsonView;
                }
                return null;
            }
        };
    }

    @Override
    public void configureViewResolvers(ViewResolverRegistry registry) {
        registry.order(0); // Устанавливает приоритет для jsonViewResolver
    }
}
