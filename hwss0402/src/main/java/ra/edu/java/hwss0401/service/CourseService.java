package ra.edu.java.hwss0401.service;

import ra.edu.java.hwss0401.model.dto.request.CourseCreateRequest;
import ra.edu.java.hwss0401.model.dto.request.CourseUpdateRequest;
import ra.edu.java.hwss0401.model.entity.Course;

import java.util.List;

public interface CourseService {
    void createCourse(CourseCreateRequest request);
    void updateCourse(long id, CourseUpdateRequest request);
}
