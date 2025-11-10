package com.example.onlineCourse.controller;

import com.example.onlineCourse.entities.Course;
import com.example.onlineCourse.entities.CourseEnrollment;
import com.example.onlineCourse.entities.User;
import com.example.onlineCourse.repository.CourseEnrollmentRepository;
import com.example.onlineCourse.service.interfaces.CourseService;
import com.example.onlineCourse.service.interfaces.VideoService;
import jakarta.servlet.http.HttpSession;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;
import org.springframework.ui.Model;

import java.util.Arrays;

import static org.junit.Assert.assertEquals;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class CourseControllerTest {

    @Mock
    private CourseEnrollmentRepository courseEnrollmentRepository;

    @Mock
    private CourseService courseService;

    @Mock
    private VideoService videoService;

    @Mock
    private HttpSession session;

    @Mock
    private Model model;

    @InjectMocks
    private CourseController courseController;

    private User testUser;
    private Course testCourse;
    private CourseEnrollment testEnrollment;

    @Before
    public void setUp() {
        testUser = User.builder()
                .id(1)
                .name("Test User")
                .email("test@test.com")
                .build();

        testCourse = new Course();
        testCourse.setId(1);
        testCourse.setCourseName("Java Programming");
        testCourse.setCourseDescription("Learn Java");

        testEnrollment = new CourseEnrollment();
        testEnrollment.setId(1);
        testEnrollment.setUserId(1);
        testEnrollment.setCourseId(1);
        testEnrollment.setUserName("Test User");
    }

    @Test
    public void testCourses() {
        when(session.getAttribute("user")).thenReturn(testUser);
        when(courseService.getCourseList(1)).thenReturn(Arrays.asList(testCourse));

        String result = courseController.courses(session, model);

        assertEquals("courses/courses", result);
        verify(model).addAttribute("courseList", Arrays.asList(testCourse));
    }

    @Test
    public void testSearch() {
        when(session.getAttribute("user")).thenReturn(testUser);
        when(courseService.search(eq("Java"), eq(1))).thenReturn(Arrays.asList(testCourse));

        String result = courseController.search(session, "Java", model);

        assertEquals("courses/courses", result);
        verify(courseService).search("Java", 1);
    }

    @Test
    public void testEnrollUser() {
        when(session.getAttribute("user")).thenReturn(testUser);
        when(courseEnrollmentRepository.save(any(CourseEnrollment.class))).thenReturn(testEnrollment);

        String result = courseController.enrollUser(session, 1, model);

        assertEquals("courses/courses", result);
        verify(courseEnrollmentRepository).save(any(CourseEnrollment.class));
    }

    @Test
    public void testMyCourses() {
        when(session.getAttribute("user")).thenReturn(testUser);
        when(courseService.getEnrolledCourseList(1)).thenReturn(Arrays.asList(testCourse));

        String result = courseController.myCourses(session, model);

        assertEquals("courses/courses", result);
        verify(courseService).getEnrolledCourseList(1);
    }

    @Test
    public void testCourseVideo_EnrolledUser() {
        when(session.getAttribute("user")).thenReturn(testUser);
        when(courseEnrollmentRepository.getCourseEnrollmentByUserId(1))
                .thenReturn(Arrays.asList(testEnrollment));
        when(courseService.findByIdIn(anyList())).thenReturn(Arrays.asList(testCourse));
        when(videoService.getVideoEmbedUrl(1)).thenReturn("https://youtube.com/embed/test");
        when(videoService.hasVideoContent(1)).thenReturn(true);

        String result = courseController.courseVideo(session, 1, model);

        assertEquals("courses/course-video", result);
        verify(videoService).getVideoEmbedUrl(1);
    }

    @Test
    public void testDeleteCourse() {
        when(session.getAttribute("user")).thenReturn(testUser);

        String result = courseController.deleteCourse(session, 1, model);

        assertEquals("courses/courses", result);
        verify(courseService).deleteById(1);
    }
}