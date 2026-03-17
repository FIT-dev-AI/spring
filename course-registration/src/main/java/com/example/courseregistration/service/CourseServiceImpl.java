package com.example.courseregistration.service;

import com.example.courseregistration.entity.Course;
import com.example.courseregistration.repository.CourseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.*;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;

    @Value("${app.upload.dir}")
    private String uploadDir;

    @Override
    public Page<Course> getAllCourses(int page, int size) {
        return courseRepository.findAll(PageRequest.of(page, size));
    }

    @Override
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    @Override
    public Course getCourseById(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found: " + id));
    }

    @Override
    public void saveCourse(Course course, MultipartFile imageFile) {
        if (imageFile != null && !imageFile.isEmpty()) {
            course.setImage(saveImage(imageFile));
        }
        courseRepository.save(course);
    }

    @Override
    public void updateCourse(Long id, Course course, MultipartFile imageFile) {
        Course existing = getCourseById(id);
        existing.setName(course.getName());
        existing.setCredits(course.getCredits());
        existing.setLecturer(course.getLecturer());
        existing.setCategory(course.getCategory());
        if (imageFile != null && !imageFile.isEmpty()) {
            existing.setImage(saveImage(imageFile));
        }
        courseRepository.save(existing);
    }

    @Override
    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }

    private String saveImage(MultipartFile file) {
        try {
            Path uploadPath = Paths.get(uploadDir);
            if (!Files.exists(uploadPath)) {
                Files.createDirectories(uploadPath);
            }
            String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
            Files.copy(file.getInputStream(),
                       uploadPath.resolve(fileName),
                       StandardCopyOption.REPLACE_EXISTING);
            return fileName;
        } catch (IOException e) {
            throw new RuntimeException("Failed to save image: " + e.getMessage());
        }
    }
}
