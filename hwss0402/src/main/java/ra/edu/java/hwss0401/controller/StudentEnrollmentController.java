package ra.edu.java.hwss0401.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.java.hwss0401.model.dto.request.EnrollmentRequest;
import ra.edu.java.hwss0401.model.dto.response.ApiResponse;
import ra.edu.java.hwss0401.service.StudentEnrollmentService;

@RestController
@RequestMapping("/api/students-enrollments")
@RequiredArgsConstructor
public class StudentEnrollmentController {
    @Autowired
    private StudentEnrollmentService studentEnrollmentService;
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> saveStudentEnrollment(@RequestBody EnrollmentRequest request) {
        studentEnrollmentService.enrollStudent(request.getStudentId(), request.getCourseId());
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Tạo students-enrollments thành công!",
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
}
