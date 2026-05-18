package ra.edu.java.hwss0401.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.java.hwss0401.model.dto.request.CourseCreateRequest;
import ra.edu.java.hwss0401.model.dto.request.CourseUpdateRequest;
import ra.edu.java.hwss0401.model.entity.Course;
import ra.edu.java.hwss0401.model.entity.Instructor;
import ra.edu.java.hwss0401.repository.CourseRepository;
import ra.edu.java.hwss0401.repository.InstructorRepository;
import ra.edu.java.hwss0401.service.CourseService;
@Service
public class CourseServiceImpl implements CourseService {
    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;
    @Autowired
    public CourseServiceImpl(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    @Override
    public void createCourse(CourseCreateRequest request) {
        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với ID: " + request.getInstructorId()));
        Course course = new Course();
        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);
        courseRepository.save(course);
    }

    @Override
    public void updateCourse(long id, CourseUpdateRequest request) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khóa học với ID: " + id));
        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với ID: " + request.getInstructorId()));
        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus());
        course.setInstructor(instructor);
        courseRepository.save(course);

    }
}
