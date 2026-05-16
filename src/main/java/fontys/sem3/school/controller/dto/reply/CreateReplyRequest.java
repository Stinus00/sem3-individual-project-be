package fontys.sem3.school.controller.dto.reply;

import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.awt.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CreateReplyRequest {

    @NotNull
    private Long userId;

    @NotNull
    private Long repliedPostId;

    @NotNull
    private String title;
    private String content;
    @Nullable
    private Image image;
}
