package com.example.onlineCourse.repository;

import com.example.onlineCourse.entities.ContactUs;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ContactUsRepository extends JpaRepository<ContactUs, Integer> {
}