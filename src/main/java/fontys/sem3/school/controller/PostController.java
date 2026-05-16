package fontys.sem3.school.controller;

import fontys.sem3.school.business.PostService;
import fontys.sem3.school.controller.converter.PostConverter;
import fontys.sem3.school.controller.dto.post.*;
import fontys.sem3.school.domain.Post;
import jakarta.annotation.security.RolesAllowed;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/posts")
@AllArgsConstructor
public class PostController {
    private final PostService postService;

    @GetMapping()
    public ResponseEntity<List<GetPostResponse>> getAllPosts() {

        List<Post> posts = postService.getPosts();
        List<GetPostResponse> response = new ArrayList<>();

        for(Post post: posts) {
            GetPostResponse postResponse = PostConverter.postConvertToGetPostResponse(post);
            response.add(postResponse);
        }

        return ResponseEntity.ok(
                response);
    }

    @RolesAllowed({"Basic", "Admin"})
    @GetMapping("HelloWorld")
    public ResponseEntity<String> helloWorld() {
        return ResponseEntity.ok("Hello World!");
    }

    @GetMapping("tag/{tag}")
    public ResponseEntity<List<GetPostResponse>> getPostsWithTag(@PathVariable String tag){

        List<Post> posts = postService.getPostsWithTag(tag);
        List<GetPostResponse> response = new ArrayList<>();

        for(Post post: posts) {
            GetPostResponse postResponse = PostConverter.postConvertToGetPostResponse(post);
            response.add(postResponse);
        }

        return ResponseEntity.ok(
                response);
    }

    @GetMapping("{id}")
    public ResponseEntity<GetPostResponse> getPost(@PathVariable Long id) {
        Post post = postService.getPostById(id);

        GetPostResponse getPostResponse = PostConverter.postConvertToGetPostResponse(post);

        return ResponseEntity.ofNullable(getPostResponse);
    }

    @GetMapping("user/{id}")
    public ResponseEntity<List<GetPostResponse>> getAllPostsUser(@PathVariable int id) {

        List<Post> posts = postService.getPostsUser(id);
        List<GetPostResponse> response = new ArrayList<>();

        for(Post post: posts) {
            GetPostResponse postResponse = PostConverter.postConvertToGetPostResponse(post);
            response.add(postResponse);
        }

        return ResponseEntity.ok(
                response);
    }

    @GetMapping("user/{id}/liked")
    public ResponseEntity<List<GetPostResponse>> findLikedPostByUserID(@PathVariable int id) {

//        List<Post> posts = likeService.findAllLikedByUser(id);
        List<GetPostResponse> response = new ArrayList<>();

//        for(Post post: posts) {
//            GetPostResponse postResponse = PostConverter.postConvertToGetPostResponse(post);
//            response.add(postResponse);
//        }

        return ResponseEntity.ok(
                response);
    }

    @RolesAllowed({"Basic", "Admin"})
    @PostMapping()
    public ResponseEntity<CreatePostResponse> createPost(@RequestBody @Valid CreatePostRequest request) {

        Post post = postService.createPost(request.getUserId(), request.getTitle(), request.getContent(), request.getImage());

        CreatePostResponse response = PostConverter.postConvertToCreatePostResponse(post);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @RolesAllowed({"Admin"})
    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletePost(@PathVariable int id)
    {
        postService.deletePost(id);
        return ResponseEntity.accepted().build();
    }
}
