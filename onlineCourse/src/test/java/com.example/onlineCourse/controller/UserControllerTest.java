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
import org.springframework.validation.BindingResult;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class UserControllerTest {

    @Mock
    private UserService userService;

    @Mock
    private EmailService emailService;

    @Mock
    private CourseController courseController;

    @Mock
    private HttpSession session;

    @Mock
    private Model model;

    @Mock
    private BindingResult bindingResult;

    @Mock
    private RedirectAttributes redirectAttributes;

    @InjectMocks
    private UserController userController;

    private User testUser;

    @Before
    public void setUp() {
        testUser = User.builder()
                .id(1)
                .name("Test User")
                .email("test@test.com")
                .password("password")
                .role("user")
                .build();
    }

    @Test
    public void testRegisterUser_Success() {
        when(bindingResult.hasErrors()).thenReturn(false);
        when(userService.isUserAlreadyExists(anyString())).thenReturn(false);
        when(userService.save(any(User.class))).thenReturn(testUser);

        String result = userController.registerUser(session, testUser, bindingResult, true, model, redirectAttributes);

        assertEquals("redirect:/login", result);
        verify(userService).save(any(User.class));
        verify(session).setAttribute("user", testUser);
    }

    @Test
    public void testRegisterUser_ValidationErrors() {
        when(bindingResult.hasErrors()).thenReturn(true);

        String result = userController.registerUser(session, testUser, bindingResult, true, model, redirectAttributes);

        assertEquals("sign-up", result);
        verify(model).addAttribute(eq("error"), anyString());
    }

    @Test
    public void testRegisterUser_DuplicateUser() {
        when(bindingResult.hasErrors()).thenReturn(false);
        when(userService.isUserAlreadyExists(anyString())).thenReturn(true);

        String result = userController.registerUser(session, testUser, bindingResult, true, model, redirectAttributes);

        assertEquals("sign-up", result);
        verify(model).addAttribute(eq("error"), anyString());
    }

    @Test
    public void testProfile() {
        when(session.getAttribute("user")).thenReturn(testUser);

        String result = userController.profile(session, model);

        assertEquals("profile", result);
        verify(model).addAttribute("user", testUser);
    }

    @Test
    public void testDeleteProfile() {
        when(session.getAttribute("user")).thenReturn(testUser);

        String result = userController.deleteUser(session, model);

        assertEquals("index", result);
        verify(userService).deleteById(1);
        verify(session).invalidate();
    }
}