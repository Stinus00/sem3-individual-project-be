package fontys.sem3.school.business;

import fontys.sem3.school.controller.dto.login.LoginRequest;
import fontys.sem3.school.controller.dto.login.LoginResponse;

public interface LoginUseCase {
    LoginResponse login(LoginRequest loginRequest);
}
