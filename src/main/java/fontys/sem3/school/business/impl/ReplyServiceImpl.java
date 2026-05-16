package fontys.sem3.school.business.impl;

import fontys.sem3.school.business.PostService;
import fontys.sem3.school.business.ReplyService;
import fontys.sem3.school.business.UserService;
import fontys.sem3.school.business.exception.InvalidUserException;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.Reply;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.ReplyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.List;

@Service
public class ReplyServiceImpl implements ReplyService {

    @Autowired
    private ReplyRepository replyRepository;
    @Autowired
    private UserService userService;
    @Autowired
    private PostService postService;

    @Override
    public Reply createReply(long userID, long repliedPost, String title, String content, Image image) {
        Reply savedReply = saveNewReply(userID, repliedPost, title, content, image);

        assert savedReply != null;
        return Reply.builder()
                .id(savedReply.getId())
                .title(title)
                .build();
    }

    private Reply saveNewReply(long userID, long repliedPost, String title, String content, Image image) {

        User user = userService.getUser(userID);

        if(user == null) {
            throw new InvalidUserException();
        }

        Post post = postService.getPostById(repliedPost);

        if(post == null) {
            throw new InvalidUserException();
        }

        Reply newReply = Reply.builder()
                .user(user)
                .post(post)
                .title(title)
                .content(content)
                .image(image)
                .build();
        return replyRepository.save(newReply);
    }

    @Override
    public void deleteReply(long replyID)
    {
        this.replyRepository.deleteById(replyID);
    }

    @Override
    public List<Reply> getRepliesPost(long repliedPost) {
        List<Reply> results;
        results = replyRepository.findAllByPostId(repliedPost);

        return results;
    }

    @Override
    public Reply getReply(long replyId) {
        return replyRepository.findById(replyId);
    }
}
