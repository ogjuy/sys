package com.example.service;

import com.example.entity.Course;
import com.example.entity.Order;
import com.example.repository.CourseRepository;
import com.example.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;
    @Autowired
    private OrderRepository orderRepository;

    private final ConcurrentHashMap<String, Object> userLocks = new ConcurrentHashMap<>();

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Course getCourseById(Long id) {
        return courseRepository.findById(id).orElse(null);
    }

    @Transactional
    public boolean grabCourse(String userId, Long courseId) {
        Object userLock = userLocks.computeIfAbsent(userId, k -> new Object());
        synchronized (userLock) {
            Order existingOrder = orderRepository.findByUserIdAndCourseId(userId, courseId);
            if (existingOrder != null) {
                return false;
            }

            Course course = courseRepository.findById(courseId).orElse(null);
            if (course == null || course.getRemaining() <= 0) {
                return false;
            }

            course.setRemaining(course.getRemaining() - 1);
            courseRepository.save(course);

            Order order = new Order();
            order.setUserId(userId);
            order.setCourseId(courseId);
            orderRepository.save(order);

            return true;
        }
    }

    public void initCourses() {
        if (courseRepository.count() == 0) {
            Course course1 = new Course();
            course1.setName("Java 核心技术");
            course1.setDescription("深入学习 Java 基础语法和核心特性");
            course1.setCapacity(50);
            course1.setRemaining(50);
            courseRepository.save(course1);

            Course course2 = new Course();
            course2.setName("Spring Boot 实战");
            course2.setDescription("从入门到精通 Spring Boot 开发");
            course2.setCapacity(30);
            course2.setRemaining(30);
            courseRepository.save(course2);

            Course course3 = new Course();
            course3.setName("前端开发基础");
            course3.setDescription("HTML、CSS、JavaScript 基础入门");
            course3.setCapacity(40);
            course3.setRemaining(40);
            courseRepository.save(course3);
        }
    }
}