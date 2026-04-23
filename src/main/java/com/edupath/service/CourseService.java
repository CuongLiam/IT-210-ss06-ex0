package com.edupath.service;

import com.edupath.model.Course;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final List<Course> courses = List.of(
            new Course("IELTS-6.5", "IELTS 6.5+", "Intermediate", 5000000,
                    "Lộ trình IELTS", "Mr A", 12, false, 10, LocalDate.now()),

            new Course("BASIC-EN", "Basic English", "Beginner", 2000000,
                    "Mất gốc", "Ms B", 8, false, 0, LocalDate.now()),

            new Course("ADV-SPEAK", "Advanced Speaking", "Advanced", 6000000,
                    "Giao tiếp nâng cao", "Mr C", 10, true, 20, LocalDate.now())
    );

    public List<Course> filter(String level, double maxPrice) {
        return courses.stream()
                .filter(c -> level.equals("ALL") || c.getLevel().equals(level))
                .filter(c -> c.getPrice() <= maxPrice)
                .collect(Collectors.toList());
    }

    public Course findByCode(String code) {
        return courses.stream()
                .filter(c -> c.getCode().equals(code))
                .findFirst()
                .orElse(null);
    }

    public boolean delete(String code) {
        Course c = findByCode(code);
        return c != null && c.getStudentCount() == 0;
    }

    public void update(Course updated) {
        for (Course c : courses) {
            if (c.getCode().equals(updated.getCode())) {
                c.setPrice(updated.getPrice());
                c.setStartDate(updated.getStartDate());
            }
        }
    }
}