package ra.edu.java.hwss0401.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.java.hwss0401.model.dto.request.StudentCreateRequest;
import ra.edu.java.hwss0401.model.dto.response.ApiResponse;
import ra.edu.java.hwss0401.service.StudentService;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    @Autowired
    private StudentService studentService;
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createStudent(@RequestBody StudentCreateRequest request){
        studentService.createStudent(request);
        return new ResponseEntity<>(new ApiResponse<Void>(
                true,
                "Tạo sinh viên thành công!",
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
}
