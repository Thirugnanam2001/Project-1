package com.example.onlineCourse.controller;

import com.example.onlineCourse.entities.User;
import com.example.onlineCourse.service.interfaces.EmailService;
import com.example.onlineCourse.service.interfaces.UserService;
import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.thymeleaf.util.StringUtils;



@Controller
@Slf4j
public class UserController {

    @Autowired
    private UserService userService;
    @Autowired
    EmailService emailService;
    @Autowired
    private CourseController courseController;


    @RequestMapping(value = "/do_register", method = RequestMethod.POST)
    public String registerUser(HttpSession session,
                               @Valid @ModelAttribute("user") User user,
                               BindingResult bindingResult,
                               @RequestParam(value = "agreement", defaultValue = "false") boolean agreement,
                               Model model, RedirectAttributes redirectAttributes) {

        try {
            // Check for validation errors
            if (bindingResult.hasErrors()) {
                log.error("Validation errors: {}", bindingResult.getAllErrors());
                model.addAttribute("error", "Please fix the validation errors");
                return "sign-up";
            }

//            if (!agreement) {
//                log.info("You have not agreed the terms and conditions.");
//                model.addAttribute("error", "You have not agreed the terms and conditions.");
//                return "sign-up";
//            }

            log.info("Attempting to register user: {}", user.getEmail());

            // Check if user already exists
            boolean isDuplicateUser = userService.isUserAlreadyExists(user.getEmail());
            if (isDuplicateUser) {
                model.addAttribute("error", "User with this email already exists.");
                log.info("User already exists in database: {}", user.getEmail());
                return "sign-up";
            }

            // Ensure role is set
            if (user.getRole() == null) {
                user.setRole("user");
            }

            // Save user
            User dbUser = userService.save(user);
            log.info("User registered successfully: {}", dbUser.getEmail());

            // Set session attributes
            session.setAttribute("user", dbUser);
            session.setAttribute("name", dbUser.getName());
            model.addAttribute("user", dbUser);

            // Send confirmation email
            try {
                emailService.sendEmail(
                        dbUser.getEmail(),
                        "Registration Successful",
                        "Dear " + user.getName() + ",\n\n" +
                                "Congratulations! You have successfully Registered to Learning Kart.\n\n" +
                                "Thank you for choosing Learning Kart for your learning needs.\n\n" +
                                "Best regards,\n" +
                                "The Let's Learn Team"
                );
            } catch (Exception e) {
                log.warn("Failed to send email: {}", e.getMessage());
                // Continue even if email fails
            }

            // Use flash attributes for redirect
            redirectAttributes.addFlashAttribute("success", "Registration successful! Please login with your credentials.");
            log.info("User {} successfully registered. Redirecting to login.", dbUser.getName());

            return "redirect:/login";

        } catch (DataIntegrityViolationException e) {
            log.error("Database constraint violation: {}", e.getMessage());
            model.addAttribute("error", "Registration failed: Email may already be in use.");
            return "sign-up";

        } catch (Exception e) {
            log.error("Unexpected error during registration: {}", e.getMessage(), e);
            model.addAttribute("error", "Registration failed due to unexpected error.");
            return "sign-up";
        }
    }


    @GetMapping(value = "/profile")
    public String profile(HttpSession session, Model model) {
        model.addAttribute("title", "Profile");
        User sessionUser = (User) session.getAttribute("user");
        model.addAttribute("user", sessionUser);
        return "profile";
    }

    @RequestMapping(value = "/update-profile", method = RequestMethod.POST)
    public String updateUser(HttpSession session, @ModelAttribute("user") User user, Model model) {
        User sessionUser = (User) session.getAttribute("user");
        log.info("USER : " + user);
        log.info("sessionUser : " + user);
        if(StringUtils.equalsIgnoreCase(sessionUser.getEmail(),user.getEmail())){
            user.setId(sessionUser.getId());
            if(StringUtils.isEmpty(user.getPassword())){
                user.setPassword(sessionUser.getPassword());
            }
            userService.save(user);
            session.setAttribute("user", user);
            session.setAttribute("name", user.getName());
            model.addAttribute("success", "Profile updated successfully.");
            log.info("Profile updated successfully.");
            return "index";
        }
        model.addAttribute("error", "Email update not allowed.");
        log.info("Email update not allowed.");
        return "profile";
    }

    @GetMapping(value = "/delete-profile")
    public String deleteUser(HttpSession session, Model model) {
        User sessionUser = (User) session.getAttribute("user");
        log.info("sessionUser : " + sessionUser);
        userService.deleteById(sessionUser.getId());
        session.invalidate();
        model.addAttribute("success", "Profile deleted successfully.");
        log.info("Profile deleted successfully.");
        return "index";
    }

}
