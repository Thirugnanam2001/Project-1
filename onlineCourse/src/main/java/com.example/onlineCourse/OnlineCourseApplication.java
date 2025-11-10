package com.example.onlineCourse;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

import lombok.extern.slf4j.Slf4j;

@SpringBootApplication
@EnableAsync
@Slf4j
public class OnlineCourseApplication {

    public static void main(String[] args) {
        try {
            // Check if this is a DevTools restart
            boolean devToolsRestart = java.lang.management.ManagementFactory.getRuntimeMXBean()
                    .getInputArguments().toString().contains("-agentlib:jdwp");

            if (!devToolsRestart) {
                log.info("Application Starting...");
            }

            SpringApplication.run(OnlineCourseApplication.class, args);

            if (!devToolsRestart) {
                log.info("Application Started Successfully.");
            }
        } catch (Exception ex) {
            // Only log real errors, not DevTools silent exits
            if (!ex.getClass().getName().contains("SilentExitException")) {
                log.error("Failed to start application: ", ex);
            }
        }
    }
}



//package com.example.onlineCourse;
//
//import org.springframework.boot.SpringApplication;
//import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
//import org.springframework.boot.autoconfigure.SpringBootApplication;
//import org.springframework.boot.autoconfigure.domain.EntityScan;
//import org.springframework.context.annotation.ComponentScan;
//import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
//
//import lombok.extern.slf4j.Slf4j;
//import org.springframework.scheduling.annotation.EnableAsync;
//
//@SpringBootApplication
//@EnableAutoConfiguration
//@EnableAsync
//@EnableJpaRepositories(basePackages = { "com.example.onlineCourse.repository"})
//@ComponentScan(basePackages = { "com.example.onlineCourse.*" })
//@EntityScan(basePackages = { "com.example.onlineCourse.entities" })
//@Slf4j
//public class OnlineCourseApplication {
//
//	public static void main(String[] args) {
//		try {
//			log.info("Application Starting...");
//			SpringApplication.run(OnlineCourseApplication.class, args);
//			log.info("Application Started Successfully.");
//		} catch (Exception ex) {
//			log.error("Failed to start application" + ex);
//		}
//	}
//
//}
