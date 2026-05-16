package fontys.sem3.school.repositories.fake;

import fontys.sem3.school.domain.Tag;
import fontys.sem3.school.persistence.PostRepository;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.persistence.impl.jpa.converters.PostEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.entity.PostEntity;

import java.util.*;

public class FakePostRepositoryImpl implements PostRepository {
    private static long NEXT_ID = 1;
    private final List<Post> savedPosts;

    public FakePostRepositoryImpl() {
        this.savedPosts = new ArrayList<>();
    }

    @Override
    public List<Post> findAll() {
        return Collections.unmodifiableList(this.savedPosts);
    }

    @Override
    public List<Post> findAllByUser(long userId) {
        List<Post> results = new ArrayList<>();
        for(Post post : this.savedPosts) {
            if(post.getUser().getId() == userId) {
                results.add(post);
            }
        }
        return Collections.unmodifiableList(results);
    }

    @Override
    public List<Post> findAllWithTag(String tag) {
        List<Post> results = new ArrayList<>();
        for(Post post : this.savedPosts) {
            for(Tag tagPost : post.getTags()) {
                if(tagPost.getTag().equals(tag)) {
                    results.add(post);
                }
            }
        }
        return Collections.unmodifiableList(results);
    }

    @Override
    public ArrayList<Tag> findTagsByPostID(long postId) {
        return null;
    }

    @Override
    public long count() {
        return this.savedPosts.size();
    }

    @Override
    public PostEntity save(PostEntity post) {
        if(post.getId() == null)
        {
            post.setId(NEXT_ID++);
            this.savedPosts.add(PostEntityConverter.convert(post));
        }
        return post;
    }

    @Override
    public boolean existsById(long postId) {
        return this.savedPosts
                .stream()
                .anyMatch(postEntity -> postEntity.getId() == postId);
    }

    @Override
    public PostEntity findById(Long postId) {
        Optional<Post> post = this.savedPosts
                .stream()
                .filter(postEntity -> Objects.equals(postEntity.getId(), postId))
                .findFirst();

        assert post.orElse(null) != null;
        return PostEntityConverter.convert(post.orElse(null));
    }

    @Override
    public void deleteById(long postId) {
        this.savedPosts.removeIf(postEntity -> postEntity.getId() == postId);
    }
}
