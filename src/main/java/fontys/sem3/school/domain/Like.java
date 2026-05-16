package fontys.sem3.school.domain;

import jakarta.annotation.Nullable;
import lombok.Builder;
import lombok.Data;

import java.awt.*;
import java.sql.Time;
import java.time.Instant;
import java.util.ArrayList;

@Data
@Builder
public class Like {
    private Long id;

    private User user;
    private Post post;

    private Instant dateTime;
}
