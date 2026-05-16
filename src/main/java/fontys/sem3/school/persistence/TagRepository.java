package fontys.sem3.school.persistence;

import fontys.sem3.school.domain.Tag;

import java.util.List;

public interface TagRepository {
    List<Tag> findAll();

    long count();

    Tag save(Tag tag);

    boolean existsById(long userId);

    boolean existsByTag(String tag);

    Tag findById(long tag);

    Tag findByTag(String tagString);

    void deleteById(long userId);
}
