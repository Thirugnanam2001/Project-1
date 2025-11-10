package com.example.onlineCourse.service.impl;

import com.example.onlineCourse.entities.Course;
import com.example.onlineCourse.entities.CourseEnrollment;
import com.example.onlineCourse.repository.CourseEnrollmentRepository;
import com.example.onlineCourse.repository.CourseRepository;
import com.example.onlineCourse.service.impl.CourseServiceImpl;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.MockitoJUnitRunner;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@RunWith(MockitoJUnitRunner.class)
public class CourseServiceImplTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private CourseEnrollmentRepository courseEnrollmentRepository;

    @InjectMocks
    private CourseServiceImpl courseService;

    private Course testCourse;
    private CourseEnrollment testEnrollment;

    @Before
    public void setUp() {
        testCourse = new Course();
        testCourse.setId(1);
        testCourse.setCourseName("Java Programming");
        testCourse.setCourseDescription("Learn Java");

        testEnrollment = new CourseEnrollment();
        testEnrollment.setId(1);
        testEnrollment.setUserId(1);
        testEnrollment.setCourseId(1);
    }

    @Test
    public void testGetCourseList_WithUserId() {
        when(courseEnrollmentRepository.getCourseEnrollmentByUserId(1))
                .thenReturn(Arrays.asList(testEnrollment));
        when(courseRepository.findAll()).thenReturn(Arrays.asList(testCourse));

        List<Course> result = courseService.getCourseList(1);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.get(0).isEnrolled());
        verify(courseRepository).findAll();
    }

    @Test
    public void testGetCourseList_NoUserId() {
        when(courseRepository.findAll()).thenReturn(Arrays.asList(testCourse));

        List<Course> result = courseService.getCourseList(null);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertFalse(result.get(0).isEnrolled());
    }

    @Test
    public void testSearch() {
        when(courseEnrollmentRepository.getCourseEnrollmentByUserId(1))
                .thenReturn(Arrays.asList(testEnrollment));
        when(courseRepository.findByCourseNameContainingIgnoreCase("Java"))
                .thenReturn(Arrays.asList(testCourse));

        List<Course> result = courseService.search("Java", 1);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Java Programming", result.get(0).getCourseName());
    }

    @Test
    public void testGetEnrolledCourseList() {
        when(courseEnrollmentRepository.getCourseEnrollmentByUserId(1))
                .thenReturn(Arrays.asList(testEnrollment));
        when(courseRepository.findByIdIn(anyList())).thenReturn(Arrays.asList(testCourse));

        List<Course> result = courseService.getEnrolledCourseList(1);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertTrue(result.get(0).isEnrolled());
    }

    @Test
    public void testFindById() {
        when(courseRepository.findById(1)).thenReturn(Optional.of(testCourse));

        Course result = courseService.findById(1);

        assertNotNull(result);
        assertEquals(Integer.valueOf(1), result.getId());
        assertEquals("Java Programming", result.getCourseName());
    }

    @Test
    public void testFindById_NotFound() {
        when(courseRepository.findById(999)).thenReturn(Optional.empty());

        Course result = courseService.findById(999);

        assertNull(result);
    }

//    @Test
//    public void testSave() {
//        when(courseRepository.save(testCourse)).thenReturn(testCourse);
//
//        Course result = courseService.save(testCourse);
//
//        assertNotNull(result);
//        verify(courseRepository).save(testCourse);
//    }
//
//    @Test
//    public void testDeleteById() {
//        courseService.deleteById(1);
//
//        verify(courseRepository).deleteById(1);
//    }
}


//package com.onlineCourse.service.impl;
//
//import com.onlineCourse.entities.Course;
//import lombok.extern.slf4j.Slf4j;
//
//import org.aspectj.lang.annotation.Before;
//import org.junit.Assert;
//import org.junit.jupiter.api.Test;
//import org.junit.runner.RunWith;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;
//
//import java.util.List;
//
//@RunWith(SpringJUnit4ClassRunner.class)
//@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
//@Slf4j
//public class CourseServiceImplTest {
//
//    @Autowired
//    CourseServiceImpl courseService;
//
//    @Before("")
//    public void setup() throws Exception {
//
//    }
//
//    @Test
//    public void testGetCourseList_ReturnResult() throws Exception {
//        List<Course> courseList = courseService.getCourseList(1);
//        log.info("courseList = " + courseList);
//        Assert.assertNotNull(courseList);
//    }
//
//}