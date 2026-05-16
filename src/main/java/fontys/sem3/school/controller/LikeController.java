package fontys.sem3.school.controller;

import fontys.sem3.school.business.LikeService;
import fontys.sem3.school.controller.converter.PostConverter;
import fontys.sem3.school.controller.converter.UserConverter;
import fontys.sem3.school.controller.dto.like.CreateLikeRequest;
import fontys.sem3.school.controller.dto.post.*;
import fontys.sem3.school.controller.dto.user.GetUserResponse;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.User;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/likes")
@AllArgsConstructor
public class LikeController {
    // changing
    private final LikeService likeService;
    private final PostController postController;
    private final SimpMessagingTemplate messagingTemplate;

    @GetMapping("user/{userId}")
    public ResponseEntity<List<GetPostResponse>> getLikedPostsUser(@PathVariable long userId) {

        List<Post> posts = likeService.findAllLikedByUser(userId);
        List<GetPostResponse> response = new ArrayList<>();

        for(Post post: posts) {
            GetPostResponse postResponse = PostConverter.postConvertToGetPostResponse(post);
            response.add(postResponse);
        }

        return ResponseEntity.ok(
                response);
    }

    @GetMapping("post/{postId}")
    public ResponseEntity<List<GetUserResponse>> getUsersLikingPost(@PathVariable Long postId) {

        List<User> users = likeService.findAllUsersLiked(postId);
        List<GetUserResponse> response = new ArrayList<>();

        for(User user: users) {
            GetUserResponse userResponse = UserConverter.userConvertUserResponse(user);
            response.add(userResponse);
        }

        return ResponseEntity.ok(
                response);
    }

    @GetMapping("post/{postId}/count")
    public ResponseEntity<Long> getPostLikeCount(@PathVariable Long postId) {

        Long count = likeService.postLikesCount(postId);

        return ResponseEntity.ok(
                count);
    }

    @RolesAllowed({"Basic", "Admin"})
    @PostMapping()
    public ResponseEntity<Long> createLike(@RequestBody @Valid CreateLikeRequest request) {

        likeService.save(request.getUserId(), request.getPostId());

        System.out.println("tetsad");

        messagingTemplate.convertAndSend("/topic/likeUpdate", postController.getPost(request.getPostId()));

        return ResponseEntity.status(HttpStatus.CREATED).body(null);
    }

    @RolesAllowed({"Basic", "Admin"})
    @DeleteMapping("user={userId}/post={postId}")
    public ResponseEntity<Void> deletePost(@PathVariable Long userId, @PathVariable Long postId)
    {
        likeService.delete(userId, postId);

        System.out.println("tets");

        messagingTemplate.convertAndSend("/topic/likeUpdate", postController.getPost(postId));

        return ResponseEntity.status(HttpStatus.ACCEPTED).build();
    }
}
