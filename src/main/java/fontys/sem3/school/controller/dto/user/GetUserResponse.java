package fontys.sem3.school.controller.dto.user;

import fontys.sem3.school.persistence.impl.jpa.entity.UserRoleEntity;
import lombok.*;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetUserResponse {
    private Long id;
    private String userName;
    private String email;
    private Set<String> role;
    private Set<Long> likedPostIds;
}
