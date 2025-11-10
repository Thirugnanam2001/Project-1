package com.example.onlineCourse.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.context.annotation.Lazy;


@NoArgsConstructor
@AllArgsConstructor
@Data
@Entity
@Lazy(value = false)
@Table(name = "contactus")
public class ContactUs {

        @Id
        @GeneratedValue(strategy = GenerationType.AUTO)
        @Column(name = "id")
        private Integer id;

        @Column(name = "name")
        @Size(min = 10, max = 200, message = "Name must be between 10 and 200 characters")
        private String name;

        @NotNull(message = "Email is Mandatory.")
        @Email(message = "Email should be valid")
        @Column(name = "email")
        private String email;

        @Column(name = "message")
        @Size(min = 10, max = 200, message = "Name must be between 10 and 200 characters")
        private String message;
}
