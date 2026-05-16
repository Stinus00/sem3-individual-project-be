package fontys.sem3.school.controller.dto.reply;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class GetAllRepliesResponse {
    private List<ReplyDTO> replyDTOs;
}
