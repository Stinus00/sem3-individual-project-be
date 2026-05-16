package fontys.sem3.school.controller.dto.tag;

import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateTagRequest {

    @NotNull
    private String tag;
}
