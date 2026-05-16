package fontys.sem3.school.controller.converter;

import fontys.sem3.school.controller.dto.user.GetAllUserResponse;
import fontys.sem3.school.controller.dto.user.GetUserResponse;
import fontys.sem3.school.controller.dto.user.UserDTO;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.impl.jpa.entity.UserRoleEntity;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public final class UserConverter {
    private UserConverter() {
    }

    public static UserDTO convert(User user) {
        return UserDTO.builder()
                .id(user.getId())
                .userName(user.getUserName())
                .email(user.getEmail())
                .build();
    }

    public static GetUserResponse userConvertUserResponse(User user) {
        List<String> roles = new ArrayList<>();
        for (UserRoleEntity userRoleEntity : user.getRoles()) {
            roles.add(userRoleEntity.getRole().toString());
        }

        return new GetUserResponse(user.getId(),
                user.getUserName(),
                user.getEmail(),
                Set.copyOf(roles),
                Set.copyOf(user.getLikes()));
    }

    public static GetAllUserResponse userConvertAllUserResponse(User user) {
        List<String> roles = new ArrayList<>();
        for (UserRoleEntity userRoleEntity : user.getRoles()) {
            roles.add(userRoleEntity.getRole().toString());
        }

        return new GetAllUserResponse(user.getId(),
                user.getUserName(),
                user.getEmail(),
                Set.copyOf(roles));
    }

//    public static GetLikesUserResponse userConvertLikesUserResponse(User user) {
//        return new GetLikesUserResponse(user.getId(),
//                user.getLikedPosts());
//    }
}
