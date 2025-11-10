package com.example.onlineCourse.entities;

import jakarta.persistence.*;

import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import jakarta.persistence.Entity;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Lazy;


@Data
@NoArgsConstructor
@Entity
@Lazy(value = false)
@Table(name="COURSE")
@JsonIdentityInfo(
		generator = ObjectIdGenerators.PropertyGenerator.class,
		property = "id",
		scope= Course.class)
public class Course {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
	@Column(name = "id")
	private Integer id;

	@Column(name = "courseName")
	private String courseName;

	@Column(name = "courseDescription")
	private String courseDescription;

	@Column(name = "duration")
	private Integer duration;

	@Column(name = "price")
	private Integer price = 0;

	@Column(name = "rating")
	private Double rating = 4.5;

	@Column(name = "trainer")
	private String trainer;

	@Transient
	private boolean isEnrolled;

	@Transient
	private String imageId;
    // New fields for video content
//    @Transient
//    private boolean videoAvailable;
//
//    @Transient
//    private String videoEmbedUrl;
//
//    @Transient
//    private String videoWatchUrl;

}
