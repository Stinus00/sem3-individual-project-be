package fontys.sem3.school.persistence.impl;

import fontys.sem3.school.domain.Like;
import fontys.sem3.school.domain.Post;
import fontys.sem3.school.domain.User;
import fontys.sem3.school.persistence.LikeRepository;
import fontys.sem3.school.persistence.impl.jpa.LikeRepositoryJPA;
import fontys.sem3.school.persistence.impl.jpa.converters.LikeEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.converters.PostEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.converters.UserEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.entity.LikeEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.PostEntity;
import fontys.sem3.school.persistence.impl.jpa.entity.UserEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;

@Repository
public class LikeRepositoryImpl implements LikeRepository {
    private final LikeRepositoryJPA likeRepositoryJPA;

    public LikeRepositoryImpl(LikeRepositoryJPA likeRepositoryJPA) {
        this.likeRepositoryJPA = likeRepositoryJPA;
    }

    @Override
    public ArrayList<Post> findAllLikedByUser(long userId) {

        ArrayList<Post> posts = new ArrayList<>();

        for(PostEntity postEntity : likeRepositoryJPA.findAllByUser(userId)) {
            posts.add(PostEntityConverter.convert(postEntity));
        }

        return posts;
    }

    @Override
    public ArrayList<User> findAllUsersLiked(long postId) {
        ArrayList<User> users = new ArrayList<>();

        for(UserEntity userEntity : likeRepositoryJPA.findAllByPost(postId)) {
            users.add(UserEntityConverter.convert(userEntity));
        }

        return users;
    }

    @Override
    public Like save(Like like) {
        likeRepositoryJPA.save(LikeEntityConverter.convert(like));
        return like;
    }

    @Override
    public LikeEntity findLike(Long userId, Long postId) {
        return likeRepositoryJPA.findByUser_IdAndPost_Id(userId, postId);
    }

    @Override
    public LikeEntity save(LikeEntity likeEntity) {
        likeRepositoryJPA.save(likeEntity);
        return likeEntity;
    }

    @Override
    public void delete(Long userId, Long postId) {
        likeRepositoryJPA.deleteByUser_IdAndPost_Id(userId, postId);
    }

    @Override
    public Long count() {
        return likeRepositoryJPA.count();
    }

    @Override
    public Long countByPost(Long postId) {
        return likeRepositoryJPA.countByPost_Id(postId);
    }
}
