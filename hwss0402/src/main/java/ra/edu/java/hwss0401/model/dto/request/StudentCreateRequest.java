package ra.edu.java.hwss0401.model.dto.request;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
@Getter
@Setter
public class StudentCreateRequest {
    private String name;
    private String email;
}
