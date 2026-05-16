package fontys.sem3.school.controller;

import fontys.sem3.school.business.LoginUseCase;
import fontys.sem3.school.business.UserService;
import fontys.sem3.school.controller.dto.login.LoginResponse;
import fontys.sem3.school.controller.dto.user.*;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.domain.UserStat;
import fontys.sem3.school.persistence.impl.jpa.entity.UserRoleEntity;
import jakarta.annotation.security.RolesAllowed;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import fontys.sem3.school.controller.converter.UserConverter;

import jakarta.validation.Valid;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@RestController
@RequestMapping("/users")
@AllArgsConstructor
public class UserController {
    private final UserService userService;
    private final LoginUseCase loginUseCase;

    @RolesAllowed({"Admin"})
    @GetMapping()
    public ResponseEntity<List<GetAllUserResponse>> getAllUsers() {
        List<User> users = userService.getUsers();
        List<GetAllUserResponse> response = new ArrayList<>();

        for(User user: users) {
            GetAllUserResponse userResponse = UserConverter.userConvertAllUserResponse(user);
            response.add(userResponse);
        }

        System.out.println(response);

        return ResponseEntity.ok(
                response);
    }

//    @RolesAllowed({"Admin", "Basic"})
    @GetMapping("{id}")
    public ResponseEntity<GetUserResponse> getUser(@PathVariable int id) {
        final User user = userService.getUser(id);

        GetUserResponse userResponse = UserConverter.userConvertUserResponse(user);

        return ResponseEntity.ofNullable(userResponse);
    }

    @RolesAllowed({"Admin"})
    @GetMapping("stats")
    public ResponseEntity<ArrayList<UserStat>> getAllLikes() {
        ArrayList<Object[]> stats = userService.getAllUsersLikeCount();
        ArrayList<UserStat> response = new ArrayList<>();

        for(Object[] row: stats) {
            UserStat userStat = UserStat.builder()
                    .userName((String) row[0])
                    .totalLikes((Long) row[1])
                    .build();
            response.add(userStat);
        }

        return ResponseEntity.ok(response);
    }

    @PostMapping()
    public ResponseEntity<LoginResponse> createUser(@RequestBody @Valid CreateUserRequest request) {

        LoginResponse response = userService.createUser(request.getUserName(), request.getEmail(), request.getPassword());

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @RolesAllowed({"Admin"})
    @PutMapping("{id}/role")
    public ResponseEntity<UpdateUserRoleResponse> updateUser(@PathVariable("id") long id,
                                           @RequestBody @Valid UpdateUserRoleRequest request)
    {
        request.setId(id);

        User user = userService.updateUserRole(request.getId(), request.getRole());
        System.out.println(user);

        Set<String> roleStrings = new HashSet<>();
        Set<UserRoleEntity> roles = user.getRoles();
        for(UserRoleEntity role: roles) {
            roleStrings.add(role.getRole().toString());
        }

        UpdateUserRoleResponse response = new UpdateUserRoleResponse(id, roleStrings);
        System.out.println(response);

        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

//    @PutMapping("{id}/likes")
//    public ResponseEntity<GetLikesUserResponse> updateUser(@PathVariable("id") long id,
//                                                              @RequestBody @Valid UpdateLikesUserRequest request)
//    {
//
//        ArrayList<Post> likedPosts = userService.updateLikesUser(id, request.getLikedPost(), request.isLiked());
//
//        GetLikesUserResponse response = new GetLikesUserResponse(id, likedPosts);
//
//        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
//    }

    @RolesAllowed({"Admin"})
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable int id)
    {
        userService.deleteUser(id);
        return ResponseEntity.accepted().build();
    }
}
