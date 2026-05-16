package fontys.sem3.school.controller.dto.post;

import fontys.sem3.school.domain.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@Builder
public class UpdateLikesPostResponse {
    private Long userId;
    private Long postId;
}
