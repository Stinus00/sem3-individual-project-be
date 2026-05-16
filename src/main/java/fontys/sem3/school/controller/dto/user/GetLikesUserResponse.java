package fontys.sem3.school.controller.dto.user;

import fontys.sem3.school.domain.Post;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetLikesUserResponse {
    private Long id;
    private ArrayList<Post> likedPosts;
}
