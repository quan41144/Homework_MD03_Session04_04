package ra.edu.java.hwss0401.service;

import ra.edu.java.hwss0401.model.dto.request.InstructorCreateRequest;
import ra.edu.java.hwss0401.model.entity.Instructor;

import java.util.List;

public interface InstructorService {
    Instructor findInstructorById(Long id);
    List<Instructor> findAllInstructors();
    Instructor createInstructor(InstructorCreateRequest request);
}
