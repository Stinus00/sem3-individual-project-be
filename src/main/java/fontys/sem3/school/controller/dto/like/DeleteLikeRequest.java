package fontys.sem3.school.controller.dto.like;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class DeleteLikeRequest {

    @NotNull
    private Long userId;
    @NotNull
    private Long postId;
}
