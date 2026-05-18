package ra.edu.java.hwss0401.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ra.edu.java.hwss0401.model.dto.request.InstructorCreateRequest;
import ra.edu.java.hwss0401.model.entity.Instructor;
import ra.edu.java.hwss0401.repository.InstructorRepository;
import ra.edu.java.hwss0401.service.InstructorService;

import java.util.List;
@Service
public class InstructorServiceImpl implements InstructorService {
    private final InstructorRepository instructorRepository;
    @Autowired
    public InstructorServiceImpl(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }
    @Override
    public Instructor findInstructorById(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Không tìm thấy giảng viên với ID: " + id));
    }

    @Override
    public List<Instructor> findAllInstructors() {
        return instructorRepository.findAll();
    }

    @Override
    public Instructor createInstructor(InstructorCreateRequest request) {
        Instructor instructor = new Instructor(request.getName(), request.getEmail());
        return instructorRepository.save(instructor);
    }
}
