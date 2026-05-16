package fontys.sem3.school.controller.dto.user;

import fontys.sem3.school.domain.Post;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private Long id;
    private String userName;
    private String email;
    private ArrayList<String> roles;
    private ArrayList<Long> likedPosts;
}
