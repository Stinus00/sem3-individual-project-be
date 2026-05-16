package fontys.sem3.school.persistence.impl.jpa.converters;

import fontys.sem3.school.domain.Like;
import fontys.sem3.school.persistence.impl.jpa.entity.LikeEntity;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public final class LikeEntityConverter {

    public static LikeEntity convert(Like like) {

        LikeEntity likeEntity = new LikeEntity();
        likeEntity.setUser(UserEntityConverter.convert(like.getUser()));
        likeEntity.setPost(PostEntityConverter.convert(like.getPost()));
        likeEntity.setDate(like.getDateTime());
        return likeEntity;
    }
}
