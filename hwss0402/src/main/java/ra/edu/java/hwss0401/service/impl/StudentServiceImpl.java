package ra.edu.java.hwss0401.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.java.hwss0401.model.dto.request.StudentCreateRequest;
import ra.edu.java.hwss0401.model.entity.Student;
import ra.edu.java.hwss0401.repository.StudentRepository;
import ra.edu.java.hwss0401.service.StudentService;
@Service
public class StudentServiceImpl implements StudentService {
    private final StudentRepository studentRepository;
    @Autowired
    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }
    @Override
    public void createStudent(StudentCreateRequest request) {
        Student student = new Student(request.getName(), request.getEmail());
        studentRepository.save(student);
    }
}
