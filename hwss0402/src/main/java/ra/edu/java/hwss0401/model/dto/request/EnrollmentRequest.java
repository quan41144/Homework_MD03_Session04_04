package ra.edu.java.hwss0401.model.dto.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Getter
@Setter
public class EnrollmentRequest {
    private Long studentId;
    private Long courseId;
}
