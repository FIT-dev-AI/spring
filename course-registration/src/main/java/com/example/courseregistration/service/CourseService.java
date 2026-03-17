package com.example.courseregistration.service;

import com.example.courseregistration.entity.Course;
import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;
import java.util.List;

public interface CourseService {
    Page<Course> getAllCourses(int page, int size);
    List<Course> getAllCourses();
    Course getCourseById(Long id);
    void saveCourse(Course course, MultipartFile imageFile);
    void updateCourse(Long id, Course course, MultipartFile imageFile);
    void deleteCourse(Long id);
}
