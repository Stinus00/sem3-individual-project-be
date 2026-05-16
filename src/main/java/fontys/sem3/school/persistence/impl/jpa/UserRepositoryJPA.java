package fontys.sem3.school.persistence.impl.jpa;

import fontys.sem3.school.persistence.impl.jpa.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.ArrayList;

public interface UserRepositoryJPA extends JpaRepository<UserEntity, Long> {
    UserEntity findByEmail(String email);

    @Query("select user.userName, COUNT(l.post) from UserEntity user INNER JOIN PostEntity p on user.id = p.user.id INNER JOIN LikeEntity l on p.id = l.post.id GROUP BY user.userName")
    ArrayList<Object[]> getCountLikesOfUsers();
}
