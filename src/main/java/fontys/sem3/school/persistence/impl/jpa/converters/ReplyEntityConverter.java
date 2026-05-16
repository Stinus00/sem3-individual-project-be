package fontys.sem3.school.persistence.impl.jpa.converters;

import fontys.sem3.school.domain.Reply;
import fontys.sem3.school.persistence.impl.jpa.entity.ReplyEntity;

public final class ReplyEntityConverter {
    private ReplyEntityConverter() {
    }

    public static Reply convert(ReplyEntity reply) {
        return Reply.builder()
                .id(reply.getId())
                .post(PostEntityConverter.convert(reply.getPost()))
                .title(reply.getTitle())
                .content(reply.getContent())
                .user(UserEntityConverter.convert(reply.getUser()))
                .image(null)
                .build();
    }

    public static ReplyEntity convert(Reply reply) {
        ReplyEntity replyEntity = new ReplyEntity();
        replyEntity.setId(reply.getId());
        replyEntity.setPost(PostEntityConverter.convert(reply.getPost()));
        replyEntity.setTitle(reply.getTitle());
        replyEntity.setContent(reply.getContent());
        replyEntity.setUser(UserEntityConverter.convert(reply.getUser()));

        return replyEntity;
    }
}
