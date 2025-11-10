package com.example.onlineCourse.service.interfaces;

public interface VideoService {

    /**
     * Get YouTube embed URL for a course
     * @param courseId the course ID
     * @return YouTube embed URL
     */
    String getVideoEmbedUrl(Integer courseId);

    /**
     * Get YouTube watch URL for a course
     * @param courseId the course ID
     * @return YouTube watch URL
     */
    String getVideoWatchUrl(Integer courseId);

    /**
     * Check if a course has video content
     * @param courseId the course ID
     * @return true if video content exists
     */
    boolean hasVideoContent(Integer courseId);
}