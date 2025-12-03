package com.college.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.college.entity.Course;
import com.college.entity.Student;
import com.college.repository.CourseRepository;
import com.college.repository.StudentRepository;

@Service
public class CollegeService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;

    public CollegeService(StudentRepository studentRepository, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
    }

    // Student operations
    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Course operations
    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }
}
