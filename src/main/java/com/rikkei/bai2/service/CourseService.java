package com.rikkei.bai2.service;

import com.rikkei.bai2.model.Course;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    private static final Logger logger = LoggerFactory.getLogger(CourseService.class);
    private final List<Course> courses = new ArrayList<>();
    private long idCounter = 1;

    public List<Course> getAll() {
        return courses;
    }

    public Course getById(Long id) {
        Optional<Course> course = courses.stream().filter(c -> c.getId().equals(id)).findFirst();
        if (course.isEmpty()) {
            logger.warn("Course not found for ID: " + id);
            return null;
        }
        return course.get();
    }

    public Course save(Course course) {
        course.setId(idCounter++);
        courses.add(course);
        logger.info("Course created successfully: " + course.getId());
        return course;
    }

    public Course update(Long id, Course courseDetails) {
        Course existing = getById(id);
        if (existing != null) {
            existing.setCourseName(courseDetails.getCourseName());
            existing.setInstructor(courseDetails.getInstructor());
            existing.setDurationHours(courseDetails.getDurationHours());
            existing.setFee(courseDetails.getFee());
            logger.info("Course updated successfully: " + id);
            return existing;
        }
        return null;
    }

    public boolean delete(Long id) {
        Course existing = getById(id);
        if (existing != null) {
            courses.remove(existing);
            return true;
        }
        return false;
    }
}
