package fontys.sem3.school.service;

import fontys.sem3.school.business.LikeService;
import fontys.sem3.school.business.exception.InvalidLikeException;
import fontys.sem3.school.business.exception.InvalidPostException;
import fontys.sem3.school.business.exception.InvalidUserException;
import fontys.sem3.school.business.impl.LikeServiceImpl;
import fontys.sem3.school.domain.*;
import fontys.sem3.school.persistence.LikeRepository;
import fontys.sem3.school.persistence.PostRepository;
import fontys.sem3.school.persistence.UserRepository;
import fontys.sem3.school.persistence.impl.jpa.entity.LikeEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.LikeEntityKey;
import fontys.sem3.school.persistence.impl.jpa.entity.PostEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.UserEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.Instant;
import java.util.*;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LikeServiceTest {

    @Mock
    private LikeRepository likeRepository;
    @Mock
    private PostRepository postRepository;
    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private LikeService likeService = new LikeServiceImpl();

    @Test
    void testGetLikesOfPost() {

        ArrayList<User> users = new ArrayList<>();
        users.add(getUserDTO());
        users.add(getUserDTO2());

        when(likeRepository.findAllUsersLiked(1L)).thenReturn(users);

        ArrayList<User> likes = likeService.findAllUsersLiked(1L);

        assertNotNull(likes);
        assertEquals(2, likes.size());
        assertEquals("test123", likes.get(0).getUserName());
        assertEquals("test321", likes.get(1).getUserName());

        verify(likeRepository, times(1)).findAllUsersLiked(1L);
    }

    @Test
    void testGetLikesOfPost_NoPostFound() {
        when(likeRepository.findAllUsersLiked(1L)).thenReturn(new ArrayList<>());

        ArrayList<User> likes = likeService.findAllUsersLiked(1L);

        assertNotNull(likes);
        assertEquals(0, likes.size());

        verify(likeRepository, times(1)).findAllUsersLiked(1L);
    }

    @Test
    void testGetLikesCountOfPost() {
        when(likeRepository.countByPost(1L)).thenReturn(2L);

        Long count = likeService.postLikesCount(1L);

        assertNotNull(count);
        assertEquals(2, count);

        verify(likeRepository, times(1)).countByPost(1L);
    }

    @Test
    void testGetLikesCountOfPost_NoPostFound() {
        when(likeRepository.countByPost(1L)).thenReturn(0L);

        Long count = likeService.postLikesCount(1L);

        assertNotNull(count);
        assertEquals(0, count);

        verify(likeRepository, times(1)).countByPost(1L);
    }

    @Test
    void testGetLikesOfUser() {

        ArrayList<Post> posts = new ArrayList<>();
        posts.add(getPostDTO());
        posts.add(getPostDTO2());

        when(likeRepository.findAllLikedByUser(1L)).thenReturn(posts);

        ArrayList<Post> likes = likeService.findAllLikedByUser(1L);

        assertNotNull(likes);
        assertEquals(2, likes.size());
        assertEquals("PostTitle 1", likes.get(0).getTitle());
        assertEquals("PostTitle 2", likes.get(1).getTitle());

        verify(likeRepository, times(1)).findAllLikedByUser(1L);
    }

    @Test
    void testGetLikesOfUser_NoUserFound() {
        when(likeRepository.findAllLikedByUser(1L)).thenReturn(new ArrayList<>());

        ArrayList<Post> likes = likeService.findAllLikedByUser(1L);

        assertNotNull(likes);
        assertEquals(0, likes.size());

        verify(likeRepository, times(1)).findAllLikedByUser(1L);
    }

    @Test
    void testLikeSave_Success() {

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUserName("User1");
        userEntity.setEmail("User@1.nl");
        userEntity.setLikes(new HashSet<>());

        PostEntity postEntity = PostEntity.builder().id(1L).title("Title 1").content("Content 1").setOfTags(Set.of()).likes(new HashSet<>()).createdAt(Instant.now()).user(userEntity).build();

        when(userRepository.findById(1L)).thenReturn(userEntity);
        when(postRepository.findById(1L)).thenReturn(postEntity);

        likeService.save(1, 1);

        verify(likeRepository, times(1)).save(any(LikeEntity.class));
        verify(userRepository, times(1)).save(any(UserEntity.class));
        verify(postRepository, times(1)).save(any(PostEntity.class));

        assertEquals(1, userEntity.getLikes().size());
        assertEquals(1, postEntity.getLikes().size());
    }

    @Test
    void testLikeSave_UserNotFound() {
        when(userRepository.findById(5L)).thenReturn(null);

        assertThrows(InvalidUserException.class, () -> {
            likeService.save(5L, 5L);
        });
    }

    @Test
    void testLikeSave_PostNotFound() {

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUserName("User1");
        userEntity.setEmail("User@1.nl");
        userEntity.setLikes(new HashSet<>());

        when(userRepository.findById(5L)).thenReturn(userEntity);
        when(postRepository.findById(5L)).thenReturn(null);

        assertThrows(InvalidPostException.class, () -> {
            likeService.save(5L, 5L);
        });
    }

    @Test
    void testLikeDelete_Success() {

        LikeEntityKey likeEntityKey = new LikeEntityKey(1L, 1L);

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUserName("User1");
        userEntity.setEmail("User@1.nl");
        userEntity.setLikes(new HashSet<>());

        PostEntity postEntity = PostEntity.builder().id(1L).title("Title 1").content("Content 1").setOfTags(Set.of()).likes(new HashSet<>()).createdAt(Instant.now()).user(userEntity).build();

        LikeEntity likeEntity =
                LikeEntity.builder()
                        .date(Instant.now())
                        .id(likeEntityKey)
                        .user(userEntity)
                        .post(postEntity)
                        .build();
        userEntity.setLikes(new HashSet<>(Set.of(likeEntity)));
        postEntity.setLikes(new HashSet<>(Set.of(likeEntity)));

        when(userRepository.findById(1L)).thenReturn(userEntity);
        when(postRepository.findById(1L)).thenReturn(postEntity);
        when(likeRepository.findLike(1L, 1L)).thenReturn(likeEntity);

        likeService.delete(1, 1);

        verify(likeRepository, times(1)).delete(any(), any());
        verify(userRepository, times(1)).save(any(UserEntity.class));
        verify(postRepository, times(1)).save(any(PostEntity.class));

        assertEquals(0, userEntity.getLikes().size());
        assertEquals(0, postEntity.getLikes().size());
    }

    @Test
    void testLikeDelete_UserNotFound() {
        // Arrange: Mock the repository method
        PostEntity postEntity = PostEntity.builder().id(5L).title("Title 1").content("Content 1").setOfTags(Set.of()).likes(new HashSet<>()).createdAt(Instant.now()).build();

        when(postRepository.findById(5L)).thenReturn(postEntity);
        when(userRepository.findById(5L)).thenReturn(null);

        assertThrows(InvalidUserException.class, () -> {
            likeService.delete(5L, 5L);
        });
    }

    @Test
    void testLikeDelete_PostNotFound() {

        when(postRepository.findById(5L)).thenReturn(null);

        assertThrows(InvalidPostException.class, () -> {
            likeService.delete(5L, 5L);
        });
    }

    @Test
    void testLikeDelete_LikeNotFound() {
        // Arrange: Mock the repository method
        PostEntity postEntity = PostEntity.builder().id(5L).title("Title 1").content("Content 1").setOfTags(Set.of()).likes(new HashSet<>()).createdAt(Instant.now()).build();

        UserEntity userEntity = new UserEntity();
        userEntity.setId(1L);
        userEntity.setUserName("User1");
        userEntity.setEmail("User@1.nl");
        userEntity.setLikes(new HashSet<>());

        when(postRepository.findById(5L)).thenReturn(postEntity);
        when(userRepository.findById(5L)).thenReturn(userEntity);
        when(likeRepository.findLike(5L, 5L)).thenReturn(null);

        assertThrows(InvalidLikeException.class, () -> {
            likeService.delete(5L, 5L);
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

    private Post getPostDTO2() {
        return Post.builder()
                .id(1L)
                .title("PostTitle 2")
                .content("PostContent 2")
                .user(getUserDTO2())
                .tags(new ArrayList<>())
                .likes(new ArrayList<>())
                .build();
    }
}
