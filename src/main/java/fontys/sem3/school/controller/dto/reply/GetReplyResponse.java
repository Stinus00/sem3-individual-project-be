package fontys.sem3.school.controller.dto.reply;

import fontys.sem3.school.controller.dto.post.GetPostResponse;
import fontys.sem3.school.controller.dto.user.GetUserResponse;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetReplyResponse {
    long id;

    GetPostResponse repliedPost;
    GetUserResponse user;

    String title;
    String content;

    Image image;
}
