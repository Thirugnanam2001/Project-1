package com.example.onlineCourse.entities;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.springframework.context.annotation.Lazy;

import jakarta.persistence.*;

@NoArgsConstructor
@Data
@Entity
@Lazy(value = false)
@Table(name = "trainer")
public class Trainer {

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

        @Column(name = "rating")
        private String rating;
}
