package fontys.sem3.school.persistence.impl;

import fontys.sem3.school.business.exception.InvalidPostException;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.Tag;
import fontys.sem3.school.persistence.PostRepository;
import fontys.sem3.school.persistence.impl.jpa.PostRepositoryJPA;
import fontys.sem3.school.persistence.impl.jpa.converters.PostEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.converters.TagEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.entity.PostEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.TagEntity;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public class PostRepositoryImpl implements PostRepository {
    private final PostRepositoryJPA postJPA;

    public PostRepositoryImpl(PostRepositoryJPA postJPA) {
        this.postJPA = postJPA;
    }

    @Override
    public List<Post> findAll() {
        List<PostEntity> postEntities = postJPA.findAllWithLikes();
        List<Post> posts = new ArrayList<>();
        for(PostEntity postEntity : postEntities) {
            Post post = PostEntityConverter.convert(postEntity);
            posts.add(post);
        }

        return posts;
    }

    private List<Post> convertPosts(List<PostEntity> postEntities) {
        List<Post> posts = new ArrayList<>();
        for(PostEntity postEntity : postEntities) {
            Post post = PostEntityConverter.convert(postEntity);
            post.setTags(findTagsByPostID(post.getId()));
            posts.add(post);
        }

        return posts;
    }

    @Override
    public ArrayList<Tag> findTagsByPostID(long postId) {

        ArrayList<Tag> tags = new ArrayList<>();

        for(TagEntity tagEntity : postJPA.findTagsByPostID(postId)) {
            tags.add(TagEntityConverter.convert(tagEntity));
        }

        return tags;
    }


    @Override
    public List<Post> findAllByUser(long userId) {
        List<PostEntity> postEntities = postJPA.findByUserId(userId);
            return convertPosts(postEntities);
    }

    @Override
    public List<Post> findAllWithTag(String tag) {
        List<PostEntity> postEntities = postJPA.findAllWithTag(tag);
        return convertPosts(postEntities);
    }

    @Override
    public long count() {
        return postJPA.count();
    }

    @Override
    public PostEntity save(PostEntity post) {
        postJPA.save(post);
        return post;
    }

    @Override
    public boolean existsById(long postId) {
        return postJPA.existsById(postId);
    }

    @Override
    public PostEntity findById(Long postId) {
        Optional<PostEntity> postEntityOptional = postJPA.findById(postId);

        if(postEntityOptional.isEmpty()) {
            throw new InvalidPostException("" + postId);
        }

        PostEntity postEntity = postEntityOptional.get();
        return postEntity;
    }

    @Override
    public void deleteById(long postId) {
        postJPA.deleteById(postId);
    }
}
