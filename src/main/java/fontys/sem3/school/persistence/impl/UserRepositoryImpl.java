package fontys.sem3.school.persistence.impl;

import fontys.sem3.school.business.exception.InvalidPostException;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.UserRepository;
import fontys.sem3.school.persistence.impl.jpa.UserRepositoryJPA;
import fontys.sem3.school.persistence.impl.jpa.converters.UserEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.entity.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class UserRepositoryImpl implements UserRepository {
    private final UserRepositoryJPA userRepositoryJPA;

    public UserRepositoryImpl(UserRepositoryJPA userRepositoryJPA) {
        this.userRepositoryJPA = userRepositoryJPA;
    }

    @Override
    public List<User> findAll() {
        List<UserEntity> userEntities = userRepositoryJPA.findAll();
        List<User> users = new ArrayList<>();
        for(UserEntity userEntity : userEntities)
            users.add(UserEntityConverter.convert(userEntity));

        return users;
    }

    @Override
    public long count() {
//        return 0;
        return userRepositoryJPA.count();
    }

    @Override
    public User save(User user) {
        userRepositoryJPA.save(UserEntityConverter.convert(user));
        return user;
    }

    @Override
    public UserEntity save(UserEntity userEntity) {
        userRepositoryJPA.save(userEntity);
        return userEntity;
    }

    @Override
    public boolean existsById(long userId) {
        return userRepositoryJPA.existsById(userId);
    }

    @Override
    public UserEntity findById(Long userId) {

        Optional<UserEntity> userEntityOptional = userRepositoryJPA.findById(userId);

        if(userEntityOptional.isEmpty()) {
            throw new InvalidPostException("" + userId);
        }

        return userEntityOptional.get();
    }

    @Override
    public UserEntity findByEmail(String email) {
        return userRepositoryJPA.findByEmail(email);
    }

    @Override
    public ArrayList<Object[]> getAllUsersLikeCount() {
        return userRepositoryJPA.getCountLikesOfUsers();
    }

    @Override
    public void deleteById(long userId) {
        userRepositoryJPA.deleteById(userId);
    }
}
