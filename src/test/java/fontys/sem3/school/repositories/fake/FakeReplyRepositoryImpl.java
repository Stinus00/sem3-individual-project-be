package fontys.sem3.school.repositories.fake;

import fontys.sem3.school.domain.Reply;
import fontys.sem3.school.persistence.ReplyRepository;

import java.util.ArrayList;
import java.util.List;

public class FakeReplyRepositoryImpl implements ReplyRepository {
    private long NEXT_ID = 1;
    private final List<Reply> savedReplies;

    public FakeReplyRepositoryImpl() {
        this.savedReplies = new ArrayList<>();
    }

    @Override
    public List<Reply> findAllByPostId(long repliedPost) { return this.savedReplies.stream().filter(reply -> reply.getPost().getId().equals(repliedPost)).toList();}

    @Override
    public long count() {
        return this.savedReplies.size();
    }

    @Override
    public Reply save(Reply reply) {
        if(reply.getId() == null)
        {
            reply.setId(NEXT_ID++);
            this.savedReplies.add(reply);
        }
        return reply;
    }

    @Override
    public boolean existsById(long postId) {
        return this.savedReplies
                .stream()
                .anyMatch(postEntity -> postEntity.getId() == postId);
    }

    @Override
    public Reply findById(long replyId) {
        return this.savedReplies
                .stream()
                .filter(replyEntity -> replyEntity.getId() == replyId)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void deleteById(long replyId) {
        this.savedReplies.removeIf(replyEntity -> replyEntity.getId() == replyId);
    }
}
