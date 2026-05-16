package fontys.sem3.school.controller.converter;

import fontys.sem3.school.controller.dto.reply.CreateReplyResponse;
import fontys.sem3.school.controller.dto.reply.GetReplyResponse;
import fontys.sem3.school.controller.dto.reply.ReplyDTO;
import fontys.sem3.school.domain.Reply;

public final class ReplyConverter {
    private ReplyConverter() {
    }

    public static ReplyDTO convert(Reply reply) {
        return ReplyDTO.builder()
                .id(reply.getId())
                .repliedPost(PostConverter.convert(reply.getPost()))
                .title(reply.getTitle())
                .content(reply.getContent())
                .user(UserConverter.convert(reply.getUser()))
                .image(reply.getImage())
                .build();
    }

    public static GetReplyResponse replyConvertToGetReplyResponse(Reply reply) {
        return new GetReplyResponse(reply.getId(),
                PostConverter.postConvertToGetPostResponse(reply.getPost()),
                UserConverter.userConvertUserResponse(reply.getUser()),
                reply.getTitle(),
                reply.getContent(),
                reply.getImage());
    }

    public static CreateReplyResponse replyConvertToCreateReplyResponse(Reply reply)
    {
        return new CreateReplyResponse(reply.getId());
    }
}
