package fontys.sem3.school.controller.dto.reply;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class CreateReplyResponse {
    private Long replyId;
}
