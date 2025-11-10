package com.example.onlineCourse.controller;

import com.example.onlineCourse.entities.Course;
import com.example.onlineCourse.entities.CourseEnrollment;
import com.example.onlineCourse.entities.User;
import com.example.onlineCourse.repository.CourseEnrollmentRepository;
import com.example.onlineCourse.service.interfaces.CourseService;
import com.example.onlineCourse.service.interfaces.VideoService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;


import java.util.List;

@Data
@Controller
@Slf4j
public class CourseController {

	@Autowired
	private CourseEnrollmentRepository courseEnrollmentRepository;

	@Autowired
	private CourseService courseService;

    @Autowired
    private VideoService videoService;

	@GetMapping("/courses")
	public String courses(HttpSession session, Model model) {
		Integer userId = getUserIdFromSession(session);
		List<Course> courseList = courseService.getCourseList(userId);
		log.info("courseList : " + courseList);
		model.addAttribute("title", "Courses");
		model.addAttribute("courseList", courseList);
		return "courses/courses";
	}

	private Integer getUserIdFromSession(HttpSession session) {
		User sessionUser = (User) session.getAttribute("user");
		return sessionUser != null ? sessionUser.getId() : null;
	}

	@PostMapping("/search")
	public String search(HttpSession session, @RequestParam(value = "searchText") String searchText, Model model) {
		Integer userId = getUserIdFromSession(session);
		log.info("Search Criteria : " + searchText);
		List<Course> courseList = courseService.search(searchText, userId);
		log.info("courseList : " + courseList);
		model.addAttribute("title", "Courses");
		model.addAttribute("courseList", courseList);
		return "courses/courses";
	}

	@RequestMapping(value = "/enroll/{id}", method = RequestMethod.GET)
	public String enrollUser(HttpSession session, @PathVariable("id") int courseId, Model model) {
		log.info("Course for Enrollment : " +  courseId);
		User sessionUser = (User) session.getAttribute("user");
		CourseEnrollment courseEnrollment = new CourseEnrollment();
		courseEnrollment.setCourseId(courseId);
		courseEnrollment.setUserId(sessionUser.getId());
		courseEnrollment.setUserName(sessionUser.getName());
		CourseEnrollment dbEnrollment = courseEnrollmentRepository.save(courseEnrollment);

		model.addAttribute("success", sessionUser.getName() + " successfully enrolled for courseId : " + courseId);
		log.info("success" +  sessionUser.getName() + " successfully enrolled for courseId : " + courseId);
		return myCourses(session, model);
	}

	@GetMapping(value = "/init-add-course")
	public String initAddCourse(Model model) {
		model.addAttribute("course", new Course());
		model.addAttribute("title", "Add Course");
		log.info("loading init-add-course..!");
		return "courses/add-course";
	}

	@RequestMapping(value = "/submit-add-course", method = RequestMethod.POST)
	public String submitAddCourse(@ModelAttribute("course") Course course, Model model) {
		Course dbCourse = courseService.save(course);
		model.addAttribute("success", dbCourse.getCourseName() + " added successfully. You can continue to add more..!");
		log.info("success - " + course.getCourseName() + " added successfully. Course =  : " + dbCourse);
		return initAddCourse(model);
	}

	@RequestMapping(value = "/init-manage-course", method = RequestMethod.POST)
	public String initManageCourse(@ModelAttribute("course") Course course, Model model) {
		model.addAttribute("course", course);
		model.addAttribute("title", "Manage Course");
		log.info("loading init-manage-course..! course=" + course);
		return "courses/manage-course";
	}

	@RequestMapping(value = "/submit-manage-course", method = RequestMethod.POST)
	public String submitManageCourse(HttpSession session, @ModelAttribute("course") Course course, Model model) {
		log.info("course=" + course);
		if(course.getId()>0){
			Course dbCourse = courseService.save(course);
			model.addAttribute("success", dbCourse.getCourseName() + " updated successfully.");
			return courses(session, model);
		}
		model.addAttribute("error", course.getCourseName() + " update failed.");
		return courses(session, model);
	}

	@RequestMapping(value = "/delete-course/{id}", method = RequestMethod.GET)
	public String deleteCourse(HttpSession session, @PathVariable("id") int id, Model model) {
		log.info("Id=" + id);
		if(id>0){
			try {
				courseService.deleteById(id);
				model.addAttribute("success", "Course with " + id + " deleted successfully.");
			} catch (Exception e) {
				log.error("Error : " + e.getLocalizedMessage());
				model.addAttribute("error", "Course with id : " + id + " delete failed with exception.");			}
			return courses(session, model);
		}
		model.addAttribute("error", "Course with id : " + id + " delete failed.");
		return courses(session, model);
	}


	@GetMapping("/my-courses")
	public String myCourses(HttpSession session,  Model model) {
		User sessionUser = (User) session.getAttribute("user");
		List<Course> courseList = courseService.getEnrolledCourseList(sessionUser.getId());
		log.info("courseList"+courseList);
		log.info("courseList : " + courseList);
		if(!courseList.isEmpty()) {
			model.addAttribute("title", "My Courses");
			model.addAttribute("courseList", courseList);
			return "courses/courses";
		}
		model.addAttribute("message","Not Enrolled for any courses");
		System.out.println("not enrolled");
		return "courses/courses";
	}

//	@RequestMapping(value = "/init-course-detail", method = RequestMethod.POST)
//	public String courseDetail(HttpSession session, @ModelAttribute  Course course,  Model model) {
//		model.addAttribute("course", course);
//		model.addAttribute("title", "Course Detail");
//		log.info("loading init-course-detail..! course=" + course);
//		return "courses/course-details" ;
//	}


    @RequestMapping(value = "/init-course-detail", method = RequestMethod.POST)
    public String courseDetail(HttpSession session, @ModelAttribute Course course, Model model) {
        // Get video URL for the course
        String videoUrl = videoService.getVideoEmbedUrl(course.getId());
        boolean hasVideo = videoService.hasVideoContent(course.getId());

        model.addAttribute("videoUrl", videoUrl);
        model.addAttribute("hasVideo", hasVideo);
        model.addAttribute("course", course);
        model.addAttribute("title", "Course Detail");
        log.info("Loading course detail for course ID: {}, Video URL: {}", course.getId(), videoUrl);
        return "courses/course-details";
    }

    /**
     * New endpoint to get video content for enrolled courses
     */
    @GetMapping(value = "/course-video/{id}")
    public String courseVideo(HttpSession session, @PathVariable("id") int courseId, Model model) {
        User sessionUser = (User) session.getAttribute("user");
        if (sessionUser == null) {
            log.warn("Unauthorized access attempt to course video");
            return "redirect:/login";
        }

        // Check if user is enrolled in this course
        List<CourseEnrollment> enrollments = courseEnrollmentRepository.getCourseEnrollmentByUserId(sessionUser.getId());
        boolean isEnrolled = enrollments.stream()
                .anyMatch(enrollment -> enrollment.getCourseId() == courseId);

        if (!isEnrolled) {
            log.warn("User {} attempted to access video for unenrolled course {}", sessionUser.getId(), courseId);
            model.addAttribute("error", "You need to enroll in this course to access the video content.");
            return courses(session, model);
        }

        Course course = courseService.findByIdIn(List.of(courseId)).stream()
                .findFirst()
                .orElse(null);

        if (course == null) {
            model.addAttribute("error", "Course not found.");
            return courses(session, model);
        }

        String videoUrl = videoService.getVideoEmbedUrl(courseId);
        boolean hasVideo = videoService.hasVideoContent(courseId);

        model.addAttribute("videoUrl", videoUrl);
        model.addAttribute("hasVideo", hasVideo);
        model.addAttribute("course", course);
        model.addAttribute("title", course.getCourseName() + " - Video Content");
        log.info("User {} accessing video for course {}", sessionUser.getId(), courseId);

        return "courses/course-video";
    }

}
