package fontys.sem3.school.domain;

import lombok.Builder;
import lombok.Data;


@Data
@Builder
public class UserStat {
    private String userName;
    private Long totalLikes;
}
