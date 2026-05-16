package fontys.sem3.school.business;

import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.User;

import java.util.ArrayList;

public interface LikeService {
    void save(long userID, long postId);

    void delete(long userId, long postId);

    ArrayList<Post> findAllLikedByUser(long userId);

    ArrayList<User> findAllUsersLiked(long postId);

    Long postLikesCount(long postId);
}
