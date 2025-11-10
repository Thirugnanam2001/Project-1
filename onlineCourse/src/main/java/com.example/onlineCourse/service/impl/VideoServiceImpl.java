package com.example.onlineCourse.service.impl;

import com.example.onlineCourse.service.interfaces.VideoService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.Map;

@Service
@Slf4j
public class VideoServiceImpl implements VideoService {

    private static final Map<Integer, String> VIDEO_MAP = createVideoMap();

    private static Map<Integer, String> createVideoMap() {
        Map<Integer, String> map = new HashMap<>();
        // Java
        map.put(1, "xTtL8E4LzTQ");
        // Springboot
        map.put(2, "-Fe0zk-F4OA");
        // Hibernate
        map.put(3, "qF20cAHKrXA");
        // Spring Data JPA
        map.put(4, "GkkcZXF-mD8");
        // Lombok
        map.put(5, "4AvlDD-Z3z4");
        // Liquibase
        map.put(6, "a1vGvdYKP2Y");
        // Thymleaf
        map.put(7, "-IMvhBWwQrc");
        // Maven
        map.put(8, "uAQs-YXnY-U");
        // MySQL
        map.put(9, "cpbd7CLAqtw");
        // HTML/CSS/Bootstrap/JQuery
        map.put(10, "R4FQks1ooUI");
        // JAVAX Validation API
        map.put(11, "O27OzPWME1Y");
        // JUnit Basics
        map.put(12, "vZm0lHciFsQ");
        // Github Basics
        map.put(13, "VIBWdLLq9kQ");
        // SLF4J
        map.put(14, "ICaDgJaHhQY");

        log.info("Video mapping initialized with {} courses", map.size());
        return map;
    }

    @Override
    public String getVideoEmbedUrl(Integer courseId) {
        if (courseId == null) {
            log.warn("Course ID is null, returning default video");
            return "https://www.youtube.com/embed/35EQXmHKZYs";
        }

        String videoId = VIDEO_MAP.getOrDefault(courseId, "35EQXmHKZYs");
        String embedUrl = "https://www.youtube.com/embed/" + videoId;

        log.info("Generated video URL for course ID {}: {}", courseId, embedUrl);
        return embedUrl;
    }

    @Override
    public String getVideoWatchUrl(Integer courseId) {
        if (courseId == null) {
            return "https://www.youtube.com/watch?v=35EQXmHKZYs";
        }

        String videoId = VIDEO_MAP.getOrDefault(courseId, "35EQXmHKZYs");
        return "https://www.youtube.com/watch?v=" + videoId;
    }

    @Override
    public boolean hasVideoContent(Integer courseId) {
        return courseId != null && VIDEO_MAP.containsKey(courseId);
    }
}