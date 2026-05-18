package ra.edu.java.hwss0401.model.dto.request;

import lombok.*;
import ra.edu.java.hwss0401.model.entity.CourseStatus;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Getter
@Setter
public class CourseUpdateRequest {
    private String title;
    private CourseStatus status;
    private Long instructorId;
}
