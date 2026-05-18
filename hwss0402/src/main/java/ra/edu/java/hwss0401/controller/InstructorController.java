package ra.edu.java.hwss0401.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ra.edu.java.hwss0401.model.dto.request.InstructorCreateRequest;
import ra.edu.java.hwss0401.model.dto.response.ApiResponse;
import ra.edu.java.hwss0401.service.InstructorService;

@RestController
@RequestMapping("/api/instructors")
public class InstructorController {
    @Autowired
    private InstructorService instructorService;
    @PostMapping
    public ResponseEntity<ApiResponse<?>> createInstructor(@RequestBody InstructorCreateRequest request){
        return new ResponseEntity<>(new ApiResponse<>(
                true,
                "Tạo giảng viên thành công!",
                instructorService.createInstructor(request),
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
}
