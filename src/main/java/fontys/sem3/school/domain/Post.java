package fontys.sem3.school.domain;

import jakarta.annotation.Nullable;
import lombok.Builder;
import lombok.Data;

import java.awt.*;
import java.time.Instant;
import java.util.ArrayList;


@Data
@Builder
public class Post {
    private Long id;

    private User user;

    private String title;
    private String content;
    private ArrayList<Tag> tags;

    private ArrayList<String> likes;

    private Instant createdAt;

    @Nullable
    private Image image;
}
