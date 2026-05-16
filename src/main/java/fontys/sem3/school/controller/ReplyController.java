package fontys.sem3.school.controller;

import fontys.sem3.school.business.ReplyService;
import fontys.sem3.school.controller.converter.ReplyConverter;
import fontys.sem3.school.controller.dto.reply.CreateReplyRequest;
import fontys.sem3.school.controller.dto.reply.CreateReplyResponse;
import fontys.sem3.school.controller.dto.reply.GetReplyResponse;
import fontys.sem3.school.domain.Reply;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/replies")
@AllArgsConstructor
public class ReplyController {
    private final ReplyService replyService;
    @RolesAllowed({"Basic", "Admin"})
    @GetMapping("/posts/{postid}")
    public ResponseEntity<List<GetReplyResponse>> getAllReplies(@PathVariable int postid) {

        List<Reply> replies = replyService.getRepliesPost(postid);
        List<GetReplyResponse> response = new ArrayList<>();

        for(Reply reply: replies) {
            GetReplyResponse replyResponse = ReplyConverter.replyConvertToGetReplyResponse(reply);
            response.add(replyResponse);
        }

        return ResponseEntity.ok(
                response);
    }

    @RolesAllowed({"Basic", "Admin"})
    @GetMapping("{id}")
    public ResponseEntity<GetReplyResponse> getReply(@PathVariable int id) {
        Reply reply = replyService.getReply(id);

        GetReplyResponse getReplyResponse = ReplyConverter.replyConvertToGetReplyResponse(reply);

        return ResponseEntity.ofNullable(getReplyResponse);
    }

    @RolesAllowed({"Basic", "Admin"})
    @PostMapping()
    public ResponseEntity<CreateReplyResponse> createReply(@RequestBody @Valid CreateReplyRequest request) {

        Reply reply = replyService.createReply(request.getUserId(), request.getRepliedPostId(), request.getTitle(), request.getContent(), request.getImage());

        CreateReplyResponse response = ReplyConverter.replyConvertToCreateReplyResponse(reply);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @RolesAllowed({"Admin"})
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteReply(@PathVariable int id)
    {
        replyService.deleteReply(id);
        return ResponseEntity.accepted().build();
    }
}
