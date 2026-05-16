package fontys.sem3.school.persistence.impl.jpa.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Table(name = "Likes")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LikeEntity {

    @EmbeddedId
    private LikeEntityKey id;

    @ManyToOne
    @MapsId("postId")
    @JoinColumn(name = "post_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private PostEntity post;

    @ManyToOne
    @MapsId("userId")
    @JoinColumn(name = "user_id")
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private UserEntity user;

    private Instant date;

}
