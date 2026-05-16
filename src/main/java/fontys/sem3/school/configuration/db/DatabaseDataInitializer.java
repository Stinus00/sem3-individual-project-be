package fontys.sem3.school.configuration.db;

import fontys.sem3.school.business.LikeService;
import fontys.sem3.school.business.PostService;
import fontys.sem3.school.business.UserService;
import fontys.sem3.school.controller.converter.UserConverter;
import fontys.sem3.school.domain.*;
import fontys.sem3.school.persistence.*;
import fontys.sem3.school.persistence.impl.jpa.converters.PostEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.converters.UserEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.entity.*;
import lombok.AllArgsConstructor;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.annotation.Profile;
import org.springframework.context.event.EventListener;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

@Profile("!test")
@Component
@AllArgsConstructor
public class DatabaseDataInitializer {
    private UserRepository userRepository;
    private PostRepository postRepository;
    private ReplyRepository replyRepository;
    private TagRepository tagRepository;
    private LikeRepository likeRepository;

    private PasswordEncoder passwordEncoder;

    private UserService userService;
    private PostService postService;
    private LikeService likeService;

    @EventListener(ApplicationReadyEvent.class)
    public void populateDatabaseInitialDummyData() {

        insertUsers();
        insertTag();
        insertPost();
        insertReply();
        insertLike();

    }

    private void insertLike() {
        if(likeRepository.count() == 0) {
            likeService.save(1,1);
            likeService.save(2,1);
            likeService.save(1,2);
        }
    }

    private void insertUsers() {

        if (userRepository.count() == 0) {

            saveUser("John Mezel", "JohnMezel@gmail.nl", passwordEncoder.encode("testpw"));
            saveUser("Alexander Oregano", "AlexanderOregano@gmail.nl", passwordEncoder.encode("testpw"));
            saveUser("Jude Smith", "JudeSmith@gmail.nl", passwordEncoder.encode("testpw"));

            UserEntity adminUser = UserEntity.builder()
                    .userName("Admin")
                    .email("admin@gmail.com")
                    .password(passwordEncoder.encode("test123"))
                    .build();
            UserRoleEntity adminRole = UserRoleEntity.builder().role(RoleEnum.Admin).user(adminUser).build();
            adminUser.setUserRoles(Set.of(adminRole));

            userRepository.save(adminUser);
        }
    }

    private void saveUser(String userName, String email, String password)
    {
        UserEntity newUser = UserEntity.builder()
                .userName(userName)
                .email(email)
                .password(password)
                .userRoles(Set.of())
                .likes(Set.of())
                .build();

        UserRoleEntity basic = UserRoleEntity.builder().role(RoleEnum.Basic).user(newUser).build();
        newUser.setUserRoles(Set.of(basic));
        userRepository.save(newUser);
    }

    private void insertTag()
    {
        if(tagRepository.count() == 0) {
            tagRepository.save(Tag.builder().tag("America").build());
            tagRepository.save(Tag.builder().tag("Oranges").build());
        }
    }

    private void insertPost()
    {
        User user1 = userService.getUser(1);
        User user2 = userService.getUser(2);

        ArrayList<Tag> tags = new ArrayList<>();
        ArrayList<Tag> tags2 = new ArrayList<>();
        ArrayList<Tag> tags3 = new ArrayList<>();

        tags.add(tagRepository.findByTag("America"));
        tags2.add(tagRepository.findByTag("Oranges"));
        tags2.add(tagRepository.findByTag("America"));
        tags3.add(tagRepository.findByTag("Oranges"));

        if (postRepository.count() == 0) {
            savePost(user1, "#America is doing great!", "I like America", tags);
            savePost(user2, "Orange Juice Prices Rising. #Oranges #America", "The Orange Prices are getting insane!\n$15.00 per Orange is just too much.\nBla bla bla", tags2);
            savePost(user1, "Orange #Oranges", "I like oranges.", tags3);
        }
    }

    private void savePost(User user, String title, String content, ArrayList<Tag> tags)
    {
        Post newPost = Post.builder()
                .user(user)
                .title(title)
                .content(content)
                .tags(tags)
                .image(null)
                .createdAt(Instant.now())
                .build();
        postRepository.save(PostEntityConverter.convert(newPost));
    }

    private void insertReply()
    {
        User user2 = userService.getUser(2);
        User user3 = userService.getUser(3);

        Post post1 = postService.getPostById(1L);
        Post post2 = postService.getPostById(2L);

        if (replyRepository.count() == 0) {

            replyRepository.save(Reply.builder().title("MURICAHHHH RRAHHHHHHH").content("I LIKE MURICAHHHH").user(user2).image(null).post(post1).build());
            replyRepository.save(Reply.builder().title("It's fine I guess").content("").user(user3).image(null).post(post1).build());
            replyRepository.save(Reply.builder().title("Inflation").content("Just bad, like how can ORANGES be $15.00 a piece??\n That's insane!").user(user3).image(null).post(post2).build());

        }
    }
}

