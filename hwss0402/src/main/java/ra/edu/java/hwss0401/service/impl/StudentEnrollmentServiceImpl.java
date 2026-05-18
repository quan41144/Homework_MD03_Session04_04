package ra.edu.java.hwss0401.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.java.hwss0401.model.entity.Course;
import ra.edu.java.hwss0401.model.entity.Student;
import ra.edu.java.hwss0401.model.entity.StudentEnrollment;
import ra.edu.java.hwss0401.repository.CourseRepository;
import ra.edu.java.hwss0401.repository.StudentEnrollmentRepository;
import ra.edu.java.hwss0401.repository.StudentRepository;
import ra.edu.java.hwss0401.service.StudentEnrollmentService;
@Service
public class StudentEnrollmentServiceImpl implements StudentEnrollmentService {
    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentEnrollmentRepository studentEnrollmentRepository;
    @Autowired
    public StudentEnrollmentServiceImpl(StudentRepository studentRepository, CourseRepository courseRepository, StudentEnrollmentRepository studentEnrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.studentEnrollmentRepository = studentEnrollmentRepository;
    }
    @Override
    public void enrollStudent(long studentId, long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy sinh viên có ID: " + studentId));
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy khóa học với ID: " + courseId));
        StudentEnrollment studentEnrollment = new StudentEnrollment();
        studentEnrollment.setStudent(student);
        studentEnrollment.setCourse(course);
        studentEnrollmentRepository.save(studentEnrollment);
    }
}
