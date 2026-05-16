package fontys.sem3.school.persistence.impl.jpa;

import fontys.sem3.school.persistence.impl.jpa.entity.LikeEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.PostEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface LikeRepositoryJPA extends JpaRepository<LikeEntity, Long> {

    @Query("select like.post from LikeEntity like where like.user.id = ?1")
    List<PostEntity> findAllByUser (Long userId);

    @Query("select like.user from LikeEntity like where like.post.id = ?1")
    List<UserEntity> findAllByPost (Long postId);

    @Query("select likeEntity from LikeEntity likeEntity where likeEntity.user.id = ?1 and likeEntity.post.id = ?2")
    LikeEntity findByUser_IdAndPost_Id(Long userId, Long postId);

    @Modifying
    @Query("delete from LikeEntity like where like.user.id = ?1 and like.post.id = ?2")
    void deleteByUser_IdAndPost_Id(Long userId, Long postId);

    @Query
    Long countByPost_Id(Long postId);
}
