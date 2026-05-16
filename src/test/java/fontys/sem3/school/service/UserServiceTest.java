package fontys.sem3.school.service;

import fontys.sem3.school.business.LoginUseCase;
import fontys.sem3.school.business.UserService;
import fontys.sem3.school.business.impl.UserServiceImpl;
import fontys.sem3.school.controller.dto.login.LoginResponse;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.UserRepository;
import fontys.sem3.school.persistence.impl.jpa.entity.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private LoginUseCase loginUseCase;

    @InjectMocks
    private UserService userService = new UserServiceImpl();

    private User user1;
    private User user2;
    private User user10;

    @BeforeEach
    void setUp() {
        user1 = User.builder().id(1L).userName("User1").email("User@1.nl").likes(Set.of()).roles(Set.of(getUserRoleEntityBasic())).build();
        user2 = User.builder().id(2L).userName("User2").email("User@2.nl").likes(Set.of()).roles(Set.of(getUserRoleEntityBasic())).build();
        user10 = User.builder().id(10L).userName("User10").email("User@10.nl").likes(Set.of()).roles(Set.of(getUserRoleEntityAdmin())).build();
    }

    @Test
    void testGetAllUsers() {
        // Arrange: Mock the repository method
        when(userRepository.findAll()).thenReturn(Arrays.asList(user1, user2, user10));

        // Act: Call the method under test
        List<User> users = userService.getUsers();

        // Assert: Verify the results
        assertNotNull(users);
        assertEquals(3, users.size());
        assertEquals("User1", users.get(0).getUserName());
        assertEquals("User2", users.get(1).getUserName());
        assertEquals("User10", users.get(2).getUserName());

        // Verify that the repository method was called exactly once
        verify(userRepository, times(1)).findAll();
    }

    @Test
    void testGetUserById() {

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUserName("User1");
        userEntity.setEmail("User@1.nl");
        userEntity.setLikes(Set.of());
        userEntity.setUserRoles(Set.of(getUserRoleEntityBasic()));

        // Arrange: Mock the repository method
        when(userRepository.findById(1L)).thenReturn(userEntity);

        // Act: Call the method under test
        User user = userService.getUser(1L);

        // Assert: Verify the results
        assertNotNull(user);
        assertEquals("User1", user.getUserName());

        // Verify that the repository method was called exactly once
        verify(userRepository, times(1)).findById(1L);
    }

    @Test
    void testGetUserById_NoUserFound() {
        // Arrange: Mock the repository method
        when(userRepository.findById(5L)).thenReturn(null);

        // Act: Call the method under test
        User user = userService.getUser(5L);

        // Assert: Verify the results
        assertNull(user);

        // Verify that the repository method was called exactly once
        verify(userRepository, times(1)).findById(5L);
    }

    @Test
    void testCreateUser() {

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUserName("User1");
        userEntity.setEmail("User@1.nl");
        userEntity.setLikes(Set.of());
        userEntity.setUserRoles(Set.of(getUserRoleEntityBasic()));

        LoginResponse loginResponse = new LoginResponse();
        loginResponse.setAccessToken("AccessToken");

        when(userRepository.save((UserEntity) any())).thenReturn(userEntity);

        when(loginUseCase.login(any())).thenReturn(loginResponse);


        LoginResponse result = userService.createUser("UserName", "User@mail.com", "testUserPw");

        System.out.println(result);

        assertNotNull(result);
        assertEquals(loginResponse.getAccessToken(), result.getAccessToken());

        verify(userRepository, times(1)).save((UserEntity) any());
    }

    @Test
    void testDeleteUser() {
        // Act: Call the method under test
        userService.deleteUser(1L);

        // Assert: Verify that deleteById was called with the correct argument
        verify(userRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeletePost_notFound() {
        // Act: Call the method under test
        userService.deleteUser(3L);

        // Assert: Verify that deleteById was called with the correct argument
        verify(userRepository, times(1)).deleteById(3L);
    }

    @Test
    void testUpdateUser() {

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUserName("User1");
        userEntity.setEmail("User@1.nl");
        userEntity.setLikes(Set.of());
        userEntity.setUserRoles(Set.of(getUserRoleEntityBasic()));

        when(userRepository.findById(1L)).thenReturn(userEntity);

        User updatedUser = userService.updateUser(1L, "User5", "User@5.nl");

        assertNotNull(updatedUser);
        assertEquals(1L, updatedUser.getId());
        assertEquals("User5", updatedUser.getUserName());
        assertEquals("User@5.nl", updatedUser.getEmail());

        verify(userRepository, times(1)).findById(1L);
    }

    @Test
    void testUpdateUser_notFound() {
        // Arrange: Mock the repository to return empty when the user is not found
        when(userRepository.findById(5L)).thenReturn(null);

        // Act & Assert: Ensure that no user is returned if the user is not found
        assertThrows(NullPointerException.class, () -> {
            userService.updateUser(5L, "User-1", "User@-1.nl");
        });

        // Verify that findById was called once
        verify(userRepository, times(1)).findById(5L);
    }

    private UserRoleEntity getUserRoleEntityBasic() {
        UserRoleEntity role = new UserRoleEntity();
        role.setRole(RoleEnum.Basic);
        return role;
    }

    private UserRoleEntity getUserRoleEntityAdmin() {
        UserRoleEntity role = new UserRoleEntity();
        role.setRole(RoleEnum.Admin);
        return role;
    }
}
