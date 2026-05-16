package fontys.sem3.school.controller.dto.user;

import fontys.sem3.school.persistence.impl.jpa.entity.UserRoleEntity;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
@AllArgsConstructor
@Builder
public class UpdateUserRoleResponse {
    private Long userId;
    private Set<String> roles;
}
