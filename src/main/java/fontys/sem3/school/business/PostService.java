package fontys.sem3.school.business;

import fontys.sem3.school.domain.Post;
import org.springframework.transaction.annotation.Transactional;

import java.awt.*;
import java.util.List;

public interface PostService {
    @Transactional
    Post getPostById(Long postId);

    @Transactional
    List<Post> getPosts();
    List<Post> getPostsUser(long userId);
    List<Post> getPostsWithTag(String tag);

    Post createPost(long userID, String title, String content, Image image);

    void deletePost(long userID);
}
