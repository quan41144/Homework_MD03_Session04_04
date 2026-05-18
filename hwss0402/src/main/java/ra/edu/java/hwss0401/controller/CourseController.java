package ra.edu.java.hwss0401.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.java.hwss0401.model.dto.request.CourseCreateRequest;
import ra.edu.java.hwss0401.model.dto.request.CourseUpdateRequest;
import ra.edu.java.hwss0401.model.dto.response.ApiResponse;
import ra.edu.java.hwss0401.service.CourseService;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    @Autowired
    private CourseService courseService;
    @PostMapping
    public ResponseEntity<ApiResponse<Void>> createCourse(@RequestBody CourseCreateRequest request){
        courseService.createCourse(request);
        return new ResponseEntity<>(new ApiResponse<Void>(
                true,
                "Tạo khóa học thành công!",
                null,
                HttpStatus.CREATED
        ), HttpStatus.CREATED);
    }
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> updateCourse(@PathVariable long id, @RequestBody CourseUpdateRequest request){
        courseService.updateCourse(id, request);
        return new ResponseEntity<>(new ApiResponse<Void>(
                true,
                "Cập nhật khóa học thành công!",
                null,
                HttpStatus.OK
        ), HttpStatus.OK);
    }
}
