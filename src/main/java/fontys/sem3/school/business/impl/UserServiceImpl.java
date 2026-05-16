package fontys.sem3.school.business.impl;

import fontys.sem3.school.business.LoginUseCase;
import fontys.sem3.school.business.UserService;
import fontys.sem3.school.controller.dto.login.LoginRequest;
import fontys.sem3.school.controller.dto.login.LoginResponse;
import fontys.sem3.school.persistence.UserRepository;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.impl.jpa.converters.UserEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.entity.RoleEnum;
import fontys.sem3.school.persistence.impl.jpa.entity.UserEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.UserRoleEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private LoginUseCase loginUseCase;

    @Override
    public LoginResponse createUser(String name, String email, String password) {
        String encodedPassword = passwordEncoder.encode(password);

        saveNewUser(name, email, encodedPassword);

        return loginUseCase.login(new LoginRequest(email, password));
    }

    private UserEntity saveNewUser(String name, String email, String password) {
        UserEntity newUser = UserEntity.builder()
                .userName(name)
                .email(email)
                .password(password)
                .userRoles(Set.of())
                .likes(Set.of())
                .build();

        UserRoleEntity basic = UserRoleEntity.builder().role(RoleEnum.Basic).user(newUser).build();
        newUser.setUserRoles(Set.of(basic));

        return userRepository.save(newUser);
    }

    @Override
    public void deleteUser(long countryID)
    {
        this.userRepository.deleteById(countryID);
    }

    @Override
    public List<User> getUsers() {
        List<User> results;
        results = userRepository.findAll();
        return results;
    }

    @Override
    public User getUser(long userId) {

        try {
            return UserEntityConverter.convert(userRepository.findById(userId));
        }
        catch (Exception e) {
            return null;
        }
    }

    @Override
    public User updateUser(long id, String name, String email) {
        User user = UserEntityConverter.convert(userRepository.findById(id));

        updateFields(name, email, user);

        return User.builder()
                .id(user.getId())
                .userName(name)
                .email(email)
                .build();
    }

    @Override
    public User updateUserRole(long id, String role) {
        UserEntity userEntity = userRepository.findById(id);

        Set<UserRoleEntity> userRoleEntities = userEntity.getUserRoles();

        Optional<UserRoleEntity> userRoleEntityOpt = userRoleEntities.stream().findFirst();

        if(userRoleEntityOpt.isEmpty())
        {
            return null;
        }

        userRoleEntityOpt.get().setRole(RoleEnum.valueOf(role));

        userEntity.setUserRoles(userRoleEntities);

        userRepository.save(userEntity);

        return User.builder()
                .id(userEntity.getId())
                .roles(userEntity.getUserRoles())
                .build();

    }

    private void updateFields(String name, String email, User user) {
        user.setEmail(email);
        user.setUserName(name);
        userRepository.save(user);
    }

    public ArrayList<Object[]> getAllUsersLikeCount()
    {
        return userRepository.getAllUsersLikeCount();
    }
}
