package com.example.MOCKsProject.event.controllertest;

import com.example.MOCKsProject.controller.eventmanagement.EventController;
import com.example.MOCKsProject.service.eventmanagement.EventService;
import com.example.MOCKsProject.service.loginregister.JwtService;
import com.example.MOCKsProject.repository.loginregister.UserRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

@WebMvcTest(EventController.class)
public abstract class BaseEventControllerTest {

    @Autowired
    protected MockMvc mockMvc;

    @Autowired
    protected ObjectMapper objectMapper;

    @MockBean
    protected EventService eventService;

    @MockBean
    protected JwtService jwtService;

    @MockBean
    protected UserRepository userRepository;
}
