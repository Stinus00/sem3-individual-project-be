package fontys.sem3.school.domain;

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
public class Reply {
    private Long id;
    private Post post;
    private User user;
    private String title;
    private String content;
    @Nullable
    private Image image;
}
