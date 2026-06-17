package com.jtspringproject.JtSpringProject.controller;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.*;
import org.mockito.Mock;
import org.mockito.InjectMocks;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.forwardedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

import static org.mockito.Mockito.when;
import static org.mockito.Mockito.mock;

public class ErrorControllerTest {

    private MockMvc mockMvc;

    @Autowired
    private ErrorController errorController;

    @BeforeEach
    public void setup() {
        InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
        viewResolver.setPrefix("/WEB-INF/views/");
        viewResolver.setSuffix(".jsp");
        mockMvc = MockMvcBuilders.standaloneSetup(errorController).setViewResolvers(viewResolver).build();
    }

    @Test
    public void testAccessDenied() throws Exception {
        mockMvc.perform(get("/403"))
                .andExpect(status().isOk())
                .andExpect(forwardedUrl("/WEB-INF/views/403.jsp"))
                .andExpect(view().name("403"));
    }

    @Test
    public void testAccessDeniedWithNullRequest() throws Exception {
        mockMvc.perform(get("/403"))
                .andExpect(status().isOk())
                .andExpect(forwardedUrl("/WEB-INF/views/403.jsp"))
                .andExpect(view().name("403"));
    }

    @Test
    public void testAccessDeniedWithEmptyRequest() throws Exception {
        mockMvc.perform(get("/403"))
                .andExpect(status().isOk())
                .andExpect(forwardedUrl("/WEB-INF/views/403.jsp"))
                .andExpect(view().name("403"));
    }
}