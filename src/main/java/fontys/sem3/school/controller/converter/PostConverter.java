package fontys.sem3.school.controller.converter;

import fontys.sem3.school.controller.dto.post.CreatePostResponse;
import fontys.sem3.school.controller.dto.post.GetPostResponse;
import fontys.sem3.school.controller.dto.post.PostDTO;
import fontys.sem3.school.domain.Post;

import java.util.Set;

public final class PostConverter {
    private PostConverter() {
    }

    public static PostDTO convert(Post post) {
        return PostDTO.builder()
                .id(post.getId())
                .title(post.getTitle())
                .content(post.getContent())
                .user(post.getUser())
                .image(post.getImage())
                .build();
    }

    public static GetPostResponse postConvertToGetPostResponse(Post post) {

        return new GetPostResponse(post.getId(),
                UserConverter.userConvertUserResponse(post.getUser()),
                post.getTitle(),
                post.getContent(),
                Set.copyOf(post.getTags()),
                Set.copyOf(post.getLikes()),
                post.getImage());
    }

    public static CreatePostResponse postConvertToCreatePostResponse(Post post)
    {
        return new CreatePostResponse(post.getId());
    }
}
