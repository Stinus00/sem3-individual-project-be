package fontys.sem3.school.persistence.impl.jpa;

import fontys.sem3.school.persistence.impl.jpa.entity.ReplyEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.ArrayList;

public interface ReplyRepositoryJPA extends JpaRepository<ReplyEntity, Long> {
    @Query("select reply from ReplyEntity reply where reply.post.id = ?1")
    ArrayList<ReplyEntity> findAllByPostId(long postId);
}
