package fontys.sem3.school.controller.dto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class UpdateUserResponse {
    private Long userId;
    private String oldName;
    private String newName;
    private String oldEmail;
    private String newEmail;
}
