package com.example.university.controller;

import com.example.university.entity.Course;
import com.example.university.entity.Lesson;
import com.example.university.service.CourseService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public String createCourse(@RequestBody Course course) {
        courseService.saveCourse(course);
        return "Course saved successfully";
    }

    @PostMapping("/{courseId}/lessons")
    public String addLesson(@PathVariable Long courseId, @RequestBody Lesson lesson) {
        courseService.addLessonToCourse(courseId, lesson);
        return "Lesson added successfully";
    }

    @GetMapping("/{id}")
    public Course getCourse(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }
}