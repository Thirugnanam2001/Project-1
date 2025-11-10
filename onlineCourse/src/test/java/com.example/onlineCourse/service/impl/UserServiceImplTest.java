package com.example.onlineCourse.service.impl;

import com.example.onlineCourse.entities.User;
import com.example.onlineCourse.repository.UserRepository;
import com.example.onlineCourse.repository.file.FileUserRepository;
import com.example.onlineCourse.service.impl.UserServiceImpl;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.context.junit4.SpringRunner;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@RunWith(SpringRunner.class)
@SpringBootTest
public class UserServiceImplTest {

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private FileUserRepository fileUserRepository;

    @Autowired
    private UserServiceImpl userService;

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
    public void testSave() {
        when(userRepository.save(testUser)).thenReturn(testUser);
        when(fileUserRepository.save(testUser)).thenReturn(testUser);

        User result = userService.save(testUser);

        assertNotNull(result);
        verify(userRepository).save(testUser);
        verify(fileUserRepository).save(testUser);
    }
}