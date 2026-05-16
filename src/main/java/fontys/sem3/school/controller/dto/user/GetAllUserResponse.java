package fontys.sem3.school.controller.dto.user;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetAllUserResponse {
    private Long id;
    private String userName;
    private String email;
    private Set<String> role;
}
