package fontys.sem3.school.business.impl;

import fontys.sem3.school.business.PostService;
import fontys.sem3.school.business.UserService;
import fontys.sem3.school.business.exception.InvalidUserException;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.Tag;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.PostRepository;
import fontys.sem3.school.persistence.TagRepository;
import fontys.sem3.school.persistence.impl.jpa.converters.PostEntityConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;
    @Autowired
    private TagRepository tagRepository;
    @Autowired
    private UserService userService;

    @Override
    public Post createPost(long userID, String title, String content, Image image) {

        ArrayList<Tag> tags = new ArrayList<>();

        Pattern pattern = Pattern.compile("#\\S+");

        Matcher matcher = pattern.matcher(title);

        while (matcher.find())
        {
            String tagString = matcher.group().substring(1);
            Tag tag = tagRepository.findByTag(tagString);
            if(tag == null)
            {
                tag = Tag.builder().tag(tagString).build();
                tagRepository.save(tag);
                tag = tagRepository.findByTag(tagString);
            }
            tags.add(tag);
        }

        Post savedPost = saveNewPost(userID, title, content, tags, image);

        assert savedPost != null;

        return Post.builder()
                .id(savedPost.getId())
                .title(title)
                .tags(tags)
                .build();
    }

    private Post saveNewPost(long userID, String title, String content, ArrayList<Tag> tags, Image image) {

        User user = userService.getUser(userID);

        if(user == null)
            throw new InvalidUserException();

        Post newPost = Post.builder()
                .user(user)
                .title(title)
                .content(content)
                .tags(tags)
                .image(image)
                .createdAt(Instant.now())
                .build();
        postRepository.save(PostEntityConverter.convert(newPost));
        return newPost;
    }

    @Override
    public void deletePost(long postID)
    {
        this.postRepository.deleteById(postID);
    }

    @Override
    public List<Post> getPosts() {
        return postRepository.findAll();
    }

    @Override
    public List<Post> getPostsUser(long userId) {
        return postRepository.findAllByUser(userId);
    }

    @Override
    public List<Post> getPostsWithTag(String tag) {
        return postRepository.findAllWithTag(tag);
    }

    @Override
    public Post getPostById(Long postId) {
        try {
            return PostEntityConverter.convert(postRepository.findById(postId));
        }
        catch (Exception e) {
            return null;
        }
    }
}
