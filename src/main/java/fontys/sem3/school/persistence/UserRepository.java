package fontys.sem3.school.persistence;

import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.impl.jpa.entity.UserEntity;

import java.util.ArrayList;
import java.util.List;

public interface UserRepository {
    List<User> findAll();

    long count();

    User save(User user);

    UserEntity save(UserEntity userEntity);

    boolean existsById(long userId);

    UserEntity findById(Long userId);

    UserEntity findByEmail(String email);

    ArrayList<Object[]> getAllUsersLikeCount();

    void deleteById(long userId);
}
