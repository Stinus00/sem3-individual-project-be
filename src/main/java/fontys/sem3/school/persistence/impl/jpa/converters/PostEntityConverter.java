package fontys.sem3.school.persistence.impl.jpa.converters;

import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.Tag;
import fontys.sem3.school.persistence.impl.jpa.entity.LikeEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.PostEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.TagEntity;
import lombok.AllArgsConstructor;

import java.util.*;

@AllArgsConstructor
public final class PostEntityConverter {

    public static Post convert(PostEntity post) {
        ArrayList<String> likes = new ArrayList<>();
        for (LikeEntity likeEntity : post.getLikes()) {
            likes.add(likeEntity.getUser().getUserName());
        }

        ArrayList<Tag> tags = new ArrayList<>();
        for(TagEntity tagEntity : post.getSetOfTags()) {
            tags.add(TagEntityConverter.convert(tagEntity));
        }

        return Post.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .likes(likes)
                .tags(tags)
                .user(UserEntityConverter.convert(post.getUser()))
                .createdAt(post.getCreatedAt())
                .image(null)
                .build();
    }

    public static PostEntity convert(Post post) {

        Set<TagEntity> tags = new HashSet<>();
        for (Tag tag: post.getTags()) {
            TagEntity tagEntity = TagEntityConverter.convert(tag);
            tags.add(tagEntity);
        }

        PostEntity postEntity = new PostEntity();
        postEntity.setId(post.getId());
        postEntity.setTitle(post.getTitle());
        postEntity.setContent(post.getContent());
        postEntity.setSetOfTags(tags);
        postEntity.setUser(UserEntityConverter.convert(post.getUser()));
        postEntity.setCreatedAt(post.getCreatedAt());
        return postEntity;
    }
}
