package fontys.sem3.school.business;

import fontys.sem3.school.domain.Reply;

import java.awt.*;
import java.util.List;

public interface ReplyService {
    Reply getReply(long replyId); // !! MAKE OPTIONAL AND FIX CODE ACCORDINGLY !!
    List<Reply> getRepliesPost(long repliedPost);

    Reply createReply(long userId, long repliedPost, String title, String content, Image image);

    void deleteReply(long replyId);
}
