package fontys.sem3.school.persistence;

import fontys.sem3.school.domain.Reply;

import java.util.List;

public interface ReplyRepository {
    List<Reply> findAllByPostId(long repliedPost);

    long count();

    Reply save(Reply reply);

    boolean existsById(long replyId);

    Reply findById(long replyId);

    void deleteById(long replyId);
}
