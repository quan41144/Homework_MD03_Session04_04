package ra.edu.java.hwss0401.model.dto.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Getter
@Setter
@Builder
public class InstructorCreateRequest {
    private String name;
    private String email;
}
