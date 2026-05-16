package fontys.sem3.school.persistence.impl.jpa.converters;

import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.impl.jpa.entity.LikeEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.UserEntity;

import java.util.ArrayList;
import java.util.Set;

public final class UserEntityConverter {
    private UserEntityConverter() {
    }

    public static User convert(UserEntity user) {
        ArrayList<Long> likedPostIds = new ArrayList<>();
        for (LikeEntity likeEntity : user.getLikes()) {
            likedPostIds.add(likeEntity.getPost().getId());
        }

        return User.builder()
                .id(user.getId())
                .userName(user.getUserName())
                .email(user.getEmail())
                .password(user.getPassword())
                .roles(user.getUserRoles())
                .likes(Set.copyOf(likedPostIds))
                .build();
    }

    public static UserEntity convert(User user) {
        UserEntity ue = new UserEntity();
        ue.setId(user.getId());
        ue.setUserName(user.getUserName());
        ue.setEmail(user.getEmail());
        ue.setPassword(user.getPassword());
        ue.setUserRoles(user.getRoles());
        return ue;
    }
}
