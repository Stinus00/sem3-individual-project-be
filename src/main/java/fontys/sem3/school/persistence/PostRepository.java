package fontys.sem3.school.persistence;

import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.Tag;
import fontys.sem3.school.persistence.impl.jpa.entity.PostEntity;

import java.util.ArrayList;
import java.util.List;

public interface PostRepository {
    List<Post> findAll();

    List<Post> findAllByUser(long userId);

    List<Post> findAllWithTag(String tag);

    ArrayList<Tag> findTagsByPostID(long postId);

    long count();

    PostEntity save(PostEntity post);

    boolean existsById(long postId);

    PostEntity findById(Long postId);

    void deleteById(long postId);
}
