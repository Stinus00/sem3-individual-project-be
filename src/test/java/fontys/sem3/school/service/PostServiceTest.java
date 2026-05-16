package fontys.sem3.school.service;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import fontys.sem3.school.business.PostService;
import fontys.sem3.school.business.UserService;
import fontys.sem3.school.business.exception.InvalidUserException;
import fontys.sem3.school.business.impl.PostServiceImpl;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.Tag;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.PostRepository;
import fontys.sem3.school.persistence.TagRepository;
import fontys.sem3.school.persistence.impl.jpa.entity.PostEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.TagEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.UserEntity;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

@ExtendWith(MockitoExtension.class)
class PostServiceTest {

    @Mock
    private PostRepository postRepository;

    @Mock
    private TagRepository tagRepository;

    @Mock
    private UserService userService;

    @InjectMocks
    private PostService postService = new PostServiceImpl();

    private Post post1;
    private Post post2;
    private Post post10;

    private TagEntity tagEntity = new TagEntity();
    private TagEntity tagEntity2 = new TagEntity();
    private Tag tag1;
    @BeforeEach
    void setUp() {
        tag1 = Tag.builder().id(1L).tag("tags").build();
        tagEntity.setTag("tags");
        tagEntity2.setTag("tags2");
        // Prepare mock data
        post1 = Post.builder().id(1L).title("Title 1").content("Content 1").user(getUserDTO()).tags(new ArrayList<>()).likes(new ArrayList<>()).build();
        post2 = Post.builder().id(2L).title("Title 2").content("Content 2").user(getUserDTO()).tags(new ArrayList<>()).likes(new ArrayList<>()).build();
        post10 = Post.builder().id(10L).title("Title 10 #tags").content("Content 10").user(getUserDTO2()).tags(tagArrayListDTO()).likes(new ArrayList<>()).build();
    }

    @Test
    void testGetAllPosts() {
        // Arrange: Mock the repository method
        when(postRepository.findAll()).thenReturn(Arrays.asList(post1, post2, post10));

        // Act: Call the method under test
        List<Post> posts = postService.getPosts();

        // Assert: Verify the results
        assertNotNull(posts);
        assertEquals(3, posts.size());
        assertEquals("Title 1", posts.get(0).getTitle());
        assertEquals("Title 2", posts.get(1).getTitle());
        assertEquals("Title 10 #tags", posts.get(2).getTitle());

        // Verify that the repository method was called exactly once
        verify(postRepository, times(1)).findAll();
    }

    @Test
    void testGetPostsUser() {
        // Arrange: Mock the repository method
        when(postRepository.findAllByUser(1L)).thenReturn(Arrays.asList(post1, post2));

        // Act: Call the method under test
        List<Post> posts = postService.getPostsUser(1L);

        // Assert: Verify the results
        assertNotNull(posts);
        assertEquals(2, posts.size());
        assertEquals("Title 1", posts.get(0).getTitle());
        assertEquals("Title 2", posts.get(1).getTitle());

        // Verify that the repository method was called exactly once
        verify(postRepository, times(1)).findAllByUser(1L);
    }

    @Test
    void testGetPostsUser_NoUserFound() {
        // Arrange: Mock the repository method
        when(postRepository.findAllByUser(3L)).thenReturn(new ArrayList<>());

        // Act: Call the method under test
        List<Post> posts = postService.getPostsUser(3L);

        // Assert: Verify the results
        assertNotNull(posts);
        assertEquals(0, posts.size());

        // Verify that the repository method was called exactly once
        verify(postRepository, times(1)).findAllByUser(3L);
    }

    @Test
    void testGetPostsTag() {
        // Arrange: Mock the repository method
        when(postRepository.findAllWithTag("tag")).thenReturn(Arrays.asList(post10));

        // Act: Call the method under test
        List<Post> posts = postService.getPostsWithTag("tag");

        // Assert: Verify the results
        assertNotNull(posts);
        assertEquals(1, posts.size());
        assertEquals("Title 10 #tags", posts.get(0).getTitle());

        // Verify that the repository method was called exactly once
        verify(postRepository, times(1)).findAllWithTag("tag");
    }

    @Test
    void testGetPostsTag_NoTagFound() {
        // Arrange: Mock the repository method
        when(postRepository.findAllWithTag("tags19")).thenReturn(new ArrayList<>());

        // Act: Call the method under test
        List<Post> posts = postService.getPostsWithTag("tags19");

        // Assert: Verify the results
        assertNotNull(posts);
        assertEquals(0, posts.size());

        // Verify that the repository method was called exactly once
        verify(postRepository, times(1)).findAllWithTag("tags19");
    }

    @Test
    void testGetPost() {

        PostEntity postEntity = PostEntity.builder().id(10L).title("Title 10 #tags").content("Content 10").setOfTags(Set.of(tagEntity)).likes(Set.of()).createdAt(Instant.now()).user(getUserEntityDTO()).build();

        // Arrange: Mock the repository method
        when(postRepository.findById(10L)).thenReturn(postEntity);

        Post testPost = postService.getPostById(10L);

        // Assert: Verify the results
        assertNotNull(testPost);
        assertEquals("Title 10 #tags", testPost.getTitle());

        // Verify that the repository method was called exactly once
        verify(postRepository, times(1)).findById(10L);
    }

    @Test
    void testGetWrongPost() {
        // Arrange: Mock the repository method
        when(postRepository.findById(-1L)).thenReturn(null);

        Post testPost = postService.getPostById(-1L);

        // Assert: Verify the results
        assertNull(testPost);

        // Verify that the repository method was called exactly once
        verify(postRepository, times(1)).findById(-1L);
    }

    @Test
    void testCreatePostWithTag() {
        when(userService.getUser(1L)).thenReturn(getUserDTO());

        PostEntity postEntity = PostEntity.builder().id(15L).title("Title 15 #tags #tags2").content("Content 15").setOfTags(Set.of(tagEntity, tagEntity2)).likes(Set.of()).createdAt(Instant.now()).user(getUserEntityDTO()).build();

        Tag tags = Tag.builder().id(1L).tag("tags").build();
        Tag tags2 = Tag.builder().id(2L).tag("tags2").build();

        when(postRepository.save(any())).thenReturn(postEntity);

        when(tagRepository.findByTag("tags")).thenReturn(tags);
        when(tagRepository.findByTag("tags2")).thenReturn(tags2);

        Post result = postService.createPost(1L, "Title 15 #tags #tags2", "Content 15", null);

        assertNotNull(result);
        assertEquals(postEntity.getTitle(), result.getTitle());

        verify(userService, times(1)).getUser(1L);

        verify(postRepository, times(1)).save(any());

        assertFalse(result.getTags().isEmpty());
        assertTrue(result.getTags().stream().anyMatch(tag -> tag.getTag().equals("tags")));
        assertTrue(result.getTags().stream().anyMatch(tag -> tag.getTag().equals("tags2")));
    }

    @Test
    void testCreatePost_noTagsInTitle() {
        when(userService.getUser(1L)).thenReturn(getUserDTO());

        PostEntity postEntity = PostEntity.builder().id(0L).title("Title").content("Content").setOfTags(Set.of()).likes(Set.of()).createdAt(Instant.now()).user(getUserEntityDTO()).build();

        when(postRepository.save(any())).thenReturn(postEntity);

        Post result = postService.createPost(1L, "Title", "Content", null);

        assertNotNull(result);
        assertEquals(postEntity.getTitle(), result.getTitle());

        // Verify postRepository.save() was called once
        verify(postRepository, times(1)).save(any());
    }

    @Test
    void testCreatePost_NoUserFound() {
        when(userService.getUser(20L)).thenReturn(null);

        assertThrows(InvalidUserException.class, () -> {
            postService.createPost(20L, "Title 10", "Content 10", null);
        });
    }

    @Test
    void testDeletePost() {
        // Act: Call the method under test
        postService.deletePost(1L);

        // Assert: Verify that deleteById was called with the correct argument
        verify(postRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeletePost_notFound() {
        // Act: Call the method under test
        postService.deletePost(3L);

        // Assert: Verify that deleteById was called with the correct argument
        verify(postRepository, times(1)).deleteById(3L);
    }

    private User getUserDTO() {
        return User.builder()
                .id(1L)
                .userName("test123")
                .email("test@123.nl")
                .likes(Set.of())
                .roles(Set.of())
                .build();
    }

    private User getUserDTO2() {
        return User.builder()
                .id(2L)
                .userName("test321")
                .email("test@321.nl")
                .likes(Set.of())
                .roles(Set.of())
                .build();
    }

    private UserEntity getUserEntityDTO() {
        return UserEntity.builder()
                .id(1L)
                .userName("test123")
                .email("test@123.nl")
                .likes(Set.of())
                .userRoles(Set.of())
                .build();
    }

    private ArrayList<Tag> tagArrayListDTO() {
        ArrayList<Tag> tags = new ArrayList<>();
        tags.add(tag1);
        return tags;
    }
}
