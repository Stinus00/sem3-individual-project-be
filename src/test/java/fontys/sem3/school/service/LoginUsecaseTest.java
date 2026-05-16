package fontys.sem3.school.service;

import fontys.sem3.school.business.LoginUseCase;
import fontys.sem3.school.business.exception.InvalidCredentialsException;
import fontys.sem3.school.business.impl.LoginUseCaseImpl;
import fontys.sem3.school.configuration.security.token.AccessTokenEncoder;
import fontys.sem3.school.controller.dto.login.LoginRequest;
import fontys.sem3.school.controller.dto.login.LoginResponse;
import fontys.sem3.school.persistence.UserRepository;
import fontys.sem3.school.persistence.impl.jpa.entity.RoleEnum;
import fontys.sem3.school.persistence.impl.jpa.entity.UserEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.UserRoleEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LoginUsecaseTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @Mock
    private AccessTokenEncoder accessTokenEncoder;

    @InjectMocks
    private LoginUseCase loginUseCase = new LoginUseCaseImpl();

    private LoginRequest loginRequest;
    private UserEntity mockUser;
    private String email = "test@example.com";
    private String password = "password123";
    private String storedPassword = "hashedPassword123";
    private String accessToken = "sampleAccessToken123";

    @BeforeEach
    void setUp() {
        loginRequest = new LoginRequest(email, password);

        mockUser = new UserEntity();
        mockUser.setEmail(email);
        mockUser.setPassword(storedPassword);
        mockUser.setUserRoles(Set.of(getUserRoleEntityBasic()));
    }

    @Test
    void testLogin_success() {
        when(userRepository.findByEmail(email)).thenReturn(mockUser);
        when(accessTokenEncoder.encode(any())).thenReturn(accessToken);
        when(passwordEncoder.matches(any(), any())).thenReturn(true);
        LoginResponse response = loginUseCase.login(loginRequest);

        assertNotNull(response);
        assertEquals(accessToken, response.getAccessToken());

        verify(userRepository, times(1)).findByEmail(email);
    }

    @Test
    void testLogin_userNotFound() {
        // Arrange: Mock the userRepository to return null when the user is not found
        when(userRepository.findByEmail(email)).thenReturn(null);

        // Act & Assert: Call the login method and expect an InvalidCredentialsException
        assertThrows(InvalidCredentialsException.class, () -> loginUseCase.login(loginRequest));

        // Verify that the userRepository's findByEmail() was called once
        verify(userRepository, times(1)).findByEmail(email);
    }

    @Test
    void testLogin_passwordMismatch() {
        when(userRepository.findByEmail(email)).thenReturn(mockUser);
        when(passwordEncoder.matches(any(), any())).thenReturn(false);

        assertThrows(InvalidCredentialsException.class, () -> loginUseCase.login(loginRequest));

        verify(userRepository, times(1)).findByEmail(email);
    }

    private UserRoleEntity getUserRoleEntityBasic() {
        UserRoleEntity role = new UserRoleEntity();
        role.setRole(RoleEnum.Basic);
        return role;
    }
}