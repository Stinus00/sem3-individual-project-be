package fontys.sem3.school.persistence.impl.jpa;

import fontys.sem3.school.persistence.impl.jpa.entity.TagEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TagRepositoryJPA extends JpaRepository<TagEntity, Long> {

    boolean existsByTag(String tag);

    TagEntity findByTag(String tag);
}
