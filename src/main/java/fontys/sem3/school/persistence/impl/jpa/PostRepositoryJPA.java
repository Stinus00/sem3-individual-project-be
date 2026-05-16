package fontys.sem3.school.persistence.impl.jpa;

import fontys.sem3.school.persistence.impl.jpa.entity.LikeEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.PostEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.TagEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.ArrayList;
import java.util.List;

public interface PostRepositoryJPA extends JpaRepository<PostEntity, Long> {

    List<PostEntity> findByUserId(long userId);

    @Query("select post from PostEntity post join post.setOfTags tag where tag.tag = ?1")
    ArrayList<PostEntity> findAllWithTag(String tag);

    @Query("select tag from PostEntity post join post.setOfTags tag where post.id = ?1")
    ArrayList<TagEntity> findTagsByPostID(long postId);

    @Query("SELECT p FROM PostEntity p left JOIN FETCH p.likes l order by p.createdAt desc")
    ArrayList<PostEntity> findAllWithLikes();

    @Query("select like from PostEntity post join post.likes like")
    ArrayList<LikeEntity> findLikedBy();
}
