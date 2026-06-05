package com.college.service;

import com.college.entity.Course;
import com.college.repository.CourseRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> getAllCourses() { return courseRepository.findAll(); }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));
    }

    public void saveCourse(Course course) { courseRepository.save(course); }
    public void deleteCourse(Long id) { courseRepository.deleteById(id); }
    public long countCourses() { return courseRepository.count(); }
}
