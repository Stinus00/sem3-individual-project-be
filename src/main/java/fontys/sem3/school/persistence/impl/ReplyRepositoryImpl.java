package fontys.sem3.school.persistence.impl;

import fontys.sem3.school.domain.Reply;
import fontys.sem3.school.persistence.ReplyRepository;
import fontys.sem3.school.persistence.impl.jpa.ReplyRepositoryJPA;
import fontys.sem3.school.persistence.impl.jpa.converters.ReplyEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.entity.ReplyEntity;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
@AllArgsConstructor
public class ReplyRepositoryImpl implements ReplyRepository {
    private final ReplyRepositoryJPA replyRepositoryJPA;

    @Override
    public List<Reply> findAllByPostId(long repliedPost) {
        ArrayList<Reply> replies = new ArrayList<>();
        ArrayList<ReplyEntity> replyEntities = replyRepositoryJPA.findAllByPostId(repliedPost);
        for(ReplyEntity reply : replyEntities)
        {
            replies.add(ReplyEntityConverter.convert(reply));
        }

        return replies;
    }

    @Override
    public long count() {
        return replyRepositoryJPA.count();
    }

    @Override
    public Reply save(Reply reply) {
        replyRepositoryJPA.save(ReplyEntityConverter.convert(reply));
        return reply;
    }

    @Override
    public boolean existsById(long replyId) {
        return replyRepositoryJPA.existsById(replyId);
    }

    @Override
    public Reply findById(long replyId) {
        return replyRepositoryJPA.findById(replyId).map(ReplyEntityConverter::convert).orElse(null);
    }

    @Override
    public void deleteById(long postId) {
        replyRepositoryJPA.deleteById(postId);
    }
}
