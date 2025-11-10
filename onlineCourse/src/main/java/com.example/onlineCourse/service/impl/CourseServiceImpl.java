package com.example.onlineCourse.service.impl;

import com.example.onlineCourse.entities.Course;
import com.example.onlineCourse.entities.CourseEnrollment;
import com.example.onlineCourse.repository.CourseEnrollmentRepository;
import com.example.onlineCourse.repository.CourseRepository;
import com.example.onlineCourse.repository.file.FileCourseRepository;
import com.example.onlineCourse.service.interfaces.CourseService;
import com.example.onlineCourse.utils.Utils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@Slf4j
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private FileCourseRepository fileCourseRepository;

    @Autowired
    private CourseEnrollmentRepository courseEnrollmentRepository;

    @Override
    public List<Course> getCourseList(Integer userId) {
        List<Integer> enrolledCourseIds = getEnrolledCourseIds(userId);
        List<Course> courseList =  courseRepository.findAll();
        return stampImageIdAndEnrollmentFlag(courseList,enrolledCourseIds);
    }

    @Override
    public List<Course> search(String searchText, Integer userId) {
        List<Integer> enrolledCourseIds = getEnrolledCourseIds(userId);
        List<Course> courseList =  courseRepository.findByCourseNameContainingIgnoreCase(searchText);
        return stampImageIdAndEnrollmentFlag(courseList, enrolledCourseIds);
    }

    private List<Course> stampImageIdAndEnrollmentFlag(List<Course> courseList, List<Integer> enrolledCourseIds) {
        return Utils.safe(courseList).stream().map(c -> {
            c.setImageId(String.valueOf(c.getId()%10));
            c.setEnrolled(enrolledCourseIds.contains(c.getId()) ? true : false);
            return c;
        }).collect(Collectors.toList());
    }

    @Override
    public List<Course> findByIdIn(List<Integer> courseIdList) {
        return courseRepository.findByIdIn(courseIdList);
    }

    @Override
    public List<Course> getEnrolledCourseList(Integer userId){
        List<Integer> enrolledCourseIds = getEnrolledCourseIds(userId);
        List<Course> courseList = findByIdIn(enrolledCourseIds);
        return stampImageIdAndEnrollmentFlag(courseList, enrolledCourseIds);
    }


    @Override
    public Course save(Course course) {
        course = courseRepository.save(course);
        fileCourseRepository.save(course);
        return course;
    }

    @Override
    public void deleteById(int id) {
        courseRepository.deleteById(id);
        fileCourseRepository.deleteById(id);
    }

    private List<Integer> getEnrolledCourseIds(Integer userId) {
        if (userId != null && userId>0) {
            List<CourseEnrollment> courseEnrollmentList = courseEnrollmentRepository.getCourseEnrollmentByUserId(userId);
            List<Integer> courseIdList = Utils.safe(courseEnrollmentList).stream().map(CourseEnrollment::getCourseId).collect(Collectors.toList());
            return (List<Integer>) Utils.safe(courseIdList);
        } else {
            return Collections.emptyList();
        }
    }

    @Override
    public Course findById(Integer id) {
        if (id == null) {
            log.warn("Attempt to find course with null ID");
            return null;
        }
        Optional<Course> course = courseRepository.findById(id);
        log.info("Found course by ID {}: {}", id, course.isPresent());
        return course.orElse(null);
    }

//    @Override
//    public List<Course> getCourseList(Integer userId) {
//        try {
//            log.info("Getting course list for user ID: {}", userId);
//            List<Integer> enrolledCourseIds = getEnrolledCourseIds(userId);
//            log.info("User {} is enrolled in {} courses", userId, enrolledCourseIds.size());
//
//            List<Course> courseList = courseRepository.findAll();
//            log.info("Found {} total courses in database", courseList.size());
//
//            List<Course> result = stampImageIdAndEnrollmentFlag(courseList, enrolledCourseIds);
//            log.info("Processed {} courses for display", result.size());
//
//            return result;
//        } catch (Exception e) {
//            log.error("Error in getCourseList for user {}: {}", userId, e.getMessage(), e);
//            return Collections.emptyList();
//        }
//    }
//
//    @Override
//    public List<Course> getEnrolledCourseList(Integer userId) {
//        try {
//            log.info("Getting enrolled courses for user ID: {}", userId);
//
//            if (userId == null || userId <= 0) {
//                log.warn("Invalid user ID: {}", userId);
//                return Collections.emptyList();
//            }
//
//            List<Integer> enrolledCourseIds = getEnrolledCourseIds(userId);
//            log.info("User {} enrolled in {} courses", userId, enrolledCourseIds.size());
//
//            if (enrolledCourseIds.isEmpty()) {
//                return Collections.emptyList();
//            }
//
//            List<Course> courseList = findByIdIn(enrolledCourseIds);
//            log.info("Found {} enrolled courses for user {}", courseList.size(), userId);
//
//            List<Course> result = stampImageIdAndEnrollmentFlag(courseList, enrolledCourseIds);
//            return result;
//        } catch (Exception e) {
//            log.error("Error in getEnrolledCourseList for user {}: {}", userId, e.getMessage(), e);
//            return Collections.emptyList();
//        }
//    }




}