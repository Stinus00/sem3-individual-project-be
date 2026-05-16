package fontys.sem3.school.controller.dto.reply;

import fontys.sem3.school.controller.dto.post.PostDTO;
import fontys.sem3.school.controller.dto.user.UserDTO;
import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ReplyDTO {
    private Long id;
    private PostDTO repliedPost;
    private UserDTO user;
    private String title;
    private String content;
    @Nullable
    private Image image;
}
