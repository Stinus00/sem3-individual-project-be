package fontys.sem3.school.persistence;

import fontys.sem3.school.domain.Like;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.impl.jpa.entity.LikeEntity;

import java.util.ArrayList;

public interface LikeRepository {
    Like save(Like like);

    LikeEntity findLike(Long userId, Long postId);

    LikeEntity save(LikeEntity likeEntity);

    void delete(Long userId, Long postId);

    Long count();

    Long countByPost(Long postId);

    ArrayList<Post> findAllLikedByUser(long userId);

    ArrayList<User> findAllUsersLiked(long postId);
}
