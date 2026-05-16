package fontys.sem3.school.service;

import fontys.sem3.school.business.PostService;
import fontys.sem3.school.business.ReplyService;
import fontys.sem3.school.business.UserService;
import fontys.sem3.school.business.exception.InvalidUserException;
import fontys.sem3.school.business.impl.ReplyServiceImpl;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.Reply;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.ReplyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReplyServiceTest {

    @Mock
    private ReplyRepository replyRepository;

    @Mock
    private UserService userService;

    @Mock
    private PostService postService;

    @InjectMocks
    private ReplyService replyService = new ReplyServiceImpl();

    private Reply reply1;
    private Reply reply10;

    @BeforeEach
    void setUp() {
        reply1 = Reply.builder().id(1L).title("Title 1").content("Content 1").user(getUserDTO()).post(getPostDTO()).build();
        reply10 = Reply.builder().id(10L).title("Title 10").content("Content 10").user(getUserDTO2()).post(getPostDTO()).build();

    }

    @Test
    void testGetRepliesByPostId() {
        // Arrange: Mock the repository method
        when(replyRepository.findAllByPostId(1L)).thenReturn(Arrays.asList(reply1, reply10));

        // Act: Call the method under test
        List<Reply> replies = replyService.getRepliesPost(1L);

        // Assert: Verify the results
        assertNotNull(replies);
        assertEquals(2, replies.size());
        assertEquals("Title 1", replies.get(0).getTitle());
        assertEquals("Title 10", replies.get(1).getTitle());

        // Verify that the repository method was called exactly once
        verify(replyRepository, times(1)).findAllByPostId(1L);
    }

    @Test
    void testGetRepliesByPostId_NotFound() {
        // Arrange: Mock the repository method
        when(replyRepository.findAllByPostId(5L)).thenReturn(new ArrayList<>());

        // Act: Call the method under test
        List<Reply> replies = replyService.getRepliesPost(5L);

        // Assert: Verify the results
        assertNotNull(replies);
        assertEquals(0, replies.size());

        // Verify that the repository method was called exactly once
        verify(replyRepository, times(1)).findAllByPostId(5L);
    }

    @Test
    void testGetReply() {
        // Arrange: Mock the repository method
        when(replyRepository.findById(1L)).thenReturn(reply1);

        // Act: Call the method under test
        Reply reply = replyService.getReply(1L);

        // Assert: Verify the results
        assertNotNull(reply);
        assertEquals("Title 1", reply.getTitle());

        // Verify that the repository method was called exactly once
        verify(replyRepository, times(1)).findById(1L);
    }

    @Test
    void testGetReply_NoUserFound() {
        // Arrange: Mock the repository method
        when(replyRepository.findById(5L)).thenReturn(null);

        // Act: Call the method under test
        Reply reply = replyService.getReply(5L);

        // Assert: Verify the results
        assertNull(reply);

        // Verify that the repository method was called exactly once
        verify(replyRepository, times(1)).findById(5L);
    }

    @Test
    void testDeleteReply() {
        // Act: Call the method under test
        replyService.deleteReply(1L);

        // Assert: Verify that deleteById was called with the correct argument
        verify(replyRepository, times(1)).deleteById(1L);
    }

    @Test
    void testDeleteReply_notFound() {
        // Act: Call the method under test
        replyService.deleteReply(3L);

        // Assert: Verify that deleteById was called with the correct argument
        verify(replyRepository, times(1)).deleteById(3L);
    }

    @Test
    void testCreateReply() {
        when(userService.getUser(1L)).thenReturn(getUserDTO());
        when(postService.getPostById(1L)).thenReturn(getPostDTO());

        when(replyRepository.save(any())).thenReturn(reply10);

        Reply result = replyService.createReply(1L, 1L, "Title 10", "Content 10", null);

        assertNotNull(result);
        assertEquals(reply10.getTitle(), result.getTitle());

        // Verify userService.getUser() was called with the correct userID
        verify(userService, times(1)).getUser(1L);

        // Verify userService.getUser() was called with the correct postId
        verify(postService, times(1)).getPostById(1L);

        // Verify postRepository.save() was called once
        verify(replyRepository, times(1)).save(any());
    }

    @Test
    void testCreateReply_NoUserFound() {
        when(userService.getUser(20L)).thenReturn(null);

        assertThrows(InvalidUserException.class, () -> {
            replyService.createReply(20L, 1L, "Title 10", "Content 10", null);
        });
    }

    @Test
    void testCreateReply_NoPostFound() {
        when(userService.getUser(1L)).thenReturn(getUserDTO());
        when(postService.getPostById(20L)).thenReturn(null);

        assertThrows(InvalidUserException.class, () -> {
            replyService.createReply(1L, 20L, "Title 10", "Content 10", null);
        });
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

    private Post getPostDTO() {
        return Post.builder()
                .id(1L)
                .title("PostTitle 1")
                .content("PostContent 1")
                .user(getUserDTO())
                .tags(new ArrayList<>())
                .likes(new ArrayList<>())
                .build();
    }
}
