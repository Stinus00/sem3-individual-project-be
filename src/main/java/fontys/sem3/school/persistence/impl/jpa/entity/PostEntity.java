package fontys.sem3.school.persistence.impl.jpa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.Set;

@Entity
@Table(name = "Post")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class PostEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id")
    private UserEntity user;

    @Column(name="title")
    private String title;
    @Column(name="content")
    private String content;
    @Column(name="createdAt")
    private Instant createdAt;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(name="t_post_tag",
            joinColumns=@JoinColumn(name="post", referencedColumnName="id"),
            inverseJoinColumns=@JoinColumn(name="tag", referencedColumnName="id"))
    private Set<TagEntity> setOfTags;

    @OneToMany(mappedBy = "post", fetch = FetchType.EAGER)
    private Set<LikeEntity> likes;
}
