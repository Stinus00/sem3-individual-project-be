package fontys.sem3.school.domain;

import fontys.sem3.school.persistence.impl.jpa.entity.UserRoleEntity;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;
import java.util.Set;


@Data
@Builder
public class User {
    private Long id;
    private String userName;
    private String email;
    private String password;
    private Set<UserRoleEntity> roles;
    private Set<Long> likes;
}
