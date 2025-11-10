package com.example.onlineCourse.controller;

import com.example.onlineCourse.entities.User;
import com.example.onlineCourse.service.interfaces.EmailService;
import com.example.onlineCourse.service.interfaces.UserService;
import jakarta.servlet.http.HttpSession;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.ui.Model;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class LoginControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private EmailService emailService;

    @Mock
    private HttpSession session;

    @Mock
    private Model model;

    @InjectMocks
    private LoginController loginController;

    private User testUser;

    @Before
    public void setUp() {
        testUser = User.builder()
                .id(1)
                .name("Test User")
                .email("test@test.com")
                .password("password")
                .build();
    }

    @Test
    public void testLoginUser_Success() {
        when(userService.isValidUser(any(User.class))).thenReturn(true);

        String result = loginController.loginUser(session, testUser, model);

        assertEquals("index", result);
        verify(session).setAttribute("user", testUser);
        verify(session).setAttribute("name", testUser.getName());
        verify(emailService).sendEmail(anyString(), anyString(), anyString());
    }

    @Test
    public void testLoginUser_InvalidCredentials() {
        when(userService.isValidUser(any(User.class))).thenReturn(false);

        String result = loginController.loginUser(session, testUser, model);

        assertEquals("login", result);
        verify(model).addAttribute("error", "Invalid email/password.");
    }

    @Test
    public void testLogout() {
        String result = loginController.logout(session, model);

        assertEquals("index", result);
        verify(session).invalidate();
        verify(model).addAttribute("success", "Logged out successfully.");
    }

    @Test
    public void testSignup() {
        String result = loginController.signup(model);

        assertEquals("sign-up", result);
        verify(model).addAttribute("user", any(User.class));
    }

    @Test
    public void testLogin() {
        String result = loginController.login(model);

        assertEquals("login", result);
        verify(model).addAttribute("user", any(User.class));
    }
}