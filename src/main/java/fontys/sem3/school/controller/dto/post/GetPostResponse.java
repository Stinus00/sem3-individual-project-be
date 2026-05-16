package fontys.sem3.school.controller.dto.post;

import fontys.sem3.school.controller.dto.user.GetUserResponse;
import fontys.sem3.school.domain.Tag;
import fontys.sem3.school.domain.User;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.*;
import java.util.ArrayList;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetPostResponse {
    long id;

    GetUserResponse user;

    String title;
    String content;
    Set<Tag> tags;

    Set<String> likes;

    Image image;
}
