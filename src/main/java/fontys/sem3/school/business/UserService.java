package fontys.sem3.school.business;

import fontys.sem3.school.controller.dto.login.LoginResponse;
import fontys.sem3.school.domain.*;

import java.util.ArrayList;
import java.util.List;

public interface UserService {
    User updateUser(long id, String name, String email);
    User updateUserRole(long id, String role);
    User getUser(long userId); // !! MAKE OPTIONAL AND FIX CODE ACCORDINGLY !!
    List<User> getUsers();

    LoginResponse createUser(String name, String email, String password);

    ArrayList<Object[]> getAllUsersLikeCount();

    void deleteUser(long userID);
}
