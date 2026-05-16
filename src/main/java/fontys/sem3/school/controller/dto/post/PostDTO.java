package fontys.sem3.school.controller.dto.post;

import fontys.sem3.school.domain.User;
import jakarta.annotation.Nullable;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.*;
import java.util.ArrayList;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PostDTO {
    private Long id;

    private User user;

    private String title;
    private String content;

    private ArrayList<Long> likes;

    @Nullable
    private Image image;
}
