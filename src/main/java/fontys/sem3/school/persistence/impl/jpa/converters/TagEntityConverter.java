package fontys.sem3.school.persistence.impl.jpa.converters;

import fontys.sem3.school.domain.Tag;
import fontys.sem3.school.persistence.impl.jpa.entity.TagEntity;
import lombok.AllArgsConstructor;

@AllArgsConstructor
public final class TagEntityConverter {

    public static Tag convert(TagEntity tag) {

        return Tag.builder()
                .id(tag.getId())
                .tag(tag.getTag())
                .build();
    }

    public static TagEntity convert(Tag tag) {

        TagEntity tagEntity = new TagEntity();
        tagEntity.setId(tag.getId());
        tagEntity.setTag(tag.getTag());
        return tagEntity;
    }
}
