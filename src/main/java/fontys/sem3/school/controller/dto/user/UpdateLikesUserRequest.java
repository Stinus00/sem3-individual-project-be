package fontys.sem3.school.controller.dto.user;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UpdateLikesUserRequest {
    @NotNull
    private long likedPost;
    private boolean liked;
}
