package fontys.sem3.school.repositories.fake;

import fontys.sem3.school.persistence.UserRepository;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.impl.jpa.converters.UserEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.entity.UserEntity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class FakeUserRepositoryImpl implements UserRepository {
    private static long NEXT_ID = 1;
    private final List<User> savedUsers;

    public FakeUserRepositoryImpl() {
        this.savedUsers = new ArrayList<>();
    }

    @Override
    public List<User> findAll() {
        return Collections.unmodifiableList(this.savedUsers);
    }

    @Override
    public long count() {
        return this.savedUsers.size();
    }

    @Override
    public User save(User user) {
        if(user.getId() == null)
        {
            user.setId(NEXT_ID++);
            this.savedUsers.add(user);
        }
        return user;
    }

    @Override
    public UserEntity save(UserEntity userEntity) {
        return null;
    }

    @Override
    public boolean existsById(long userId) {
        return this.savedUsers
                .stream()
                .anyMatch(userEntity -> userEntity.getId() == userId);
    }

    @Override
    public UserEntity findById(Long userId) {
        User user = this.savedUsers
                .stream()
                .filter(userEntity -> Objects.equals(userEntity.getId(), userId))
                .findFirst()
                .orElse(null);
        assert user != null;
        return UserEntityConverter.convert(user);
    }

    @Override
    public UserEntity findByEmail(String email) {
        User user = this.savedUsers
                .stream()
                .filter(userEntity -> Objects.equals(userEntity.getEmail(), email))
                .findFirst()
                .orElse(null);
        assert user != null;
        return UserEntityConverter.convert(user);
    }

    @Override
    public ArrayList<Object[]> getAllUsersLikeCount() {
        return new ArrayList<>();
    }

    @Override
    public void deleteById(long userId) {
        this.savedUsers.removeIf(userEntity -> userEntity.getId() == userId);
    }
}
