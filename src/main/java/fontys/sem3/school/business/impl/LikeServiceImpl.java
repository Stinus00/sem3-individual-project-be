package fontys.sem3.school.business.impl;

import fontys.sem3.school.business.LikeService;
import fontys.sem3.school.business.exception.InvalidLikeException;
import fontys.sem3.school.business.exception.InvalidPostException;
import fontys.sem3.school.business.exception.InvalidUserException;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.LikeRepository;
import fontys.sem3.school.persistence.PostRepository;
import fontys.sem3.school.persistence.UserRepository;
import fontys.sem3.school.persistence.impl.jpa.entity.*;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.Set;

@Service
public class LikeServiceImpl implements LikeService {

    @Autowired
    private LikeRepository likeRepository;
    @Autowired
    private PostRepository postRepository;
    @Autowired
    private UserRepository userRepository;

    @Override
    public void save(long userID, long postId) {

        UserEntity user = userRepository.findById(userID);

        if(user == null) {
            throw new InvalidUserException();
        }

        PostEntity post = postRepository.findById(postId);

        if(post == null) {
            throw new InvalidPostException();
        }

        LikeEntity like = LikeEntity.builder().id(new LikeEntityKey(postId, userID)).post(post).user(user).date(Instant.now()).build();
        likeRepository.save(like);

        Set<LikeEntity> likes = post.getLikes();
        likes.add(like);
        post.setLikes(likes);

        Set<LikeEntity> likesUser = user.getLikes();
        likesUser.add(like);
        user.setLikes(likesUser);

        postRepository.save(post);
        userRepository.save(user);
    }

    @Transactional
    @Override
    public void delete(long userId, long postId) {

        PostEntity post = postRepository.findById(postId);

        if(post == null) {
            throw new InvalidPostException();
        }

        UserEntity user = userRepository.findById(userId);

        if(user == null) {
            throw new InvalidUserException();
        }

        LikeEntity like = likeRepository.findLike(userId, postId);

        if(like == null) {
            throw new InvalidLikeException();
        }

        Set<LikeEntity> likes = post.getLikes();
        likes.remove(like);
        post.setLikes(likes);

        Set<LikeEntity> likesUser = user.getLikes();
        likesUser.remove(like);
        user.setLikes(likesUser);

        postRepository.save(post);
        userRepository.save(user);

        likeRepository.delete(userId, postId);
    }

    @Override
    public ArrayList<Post> findAllLikedByUser(long userId) {
        return likeRepository.findAllLikedByUser(userId);
    }

    @Override
    public ArrayList<User> findAllUsersLiked(long postId) {
        return likeRepository.findAllUsersLiked(postId);
    }

    @Override
    public Long postLikesCount(long postId) {
        return likeRepository.countByPost(postId);
    }
}
