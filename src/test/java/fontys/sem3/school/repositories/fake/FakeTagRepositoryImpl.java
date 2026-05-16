package fontys.sem3.school.repositories.fake;

import fontys.sem3.school.domain.Tag;
import fontys.sem3.school.persistence.TagRepository;

import java.util.ArrayList;
import java.util.List;

public class FakeTagRepositoryImpl implements TagRepository {
    private long NEXT_ID = 1;
    private final List<Tag> savedTags;

    public FakeTagRepositoryImpl() {
        this.savedTags = new ArrayList<>();
    }

    @Override
    public List<Tag> findAll() {
        return savedTags;
    }

    @Override
    public long count() {
        return this.savedTags.size();
    }

    @Override
    public Tag save(Tag tag) {
        if(tag.getId() == null)
        {
            tag.setId(NEXT_ID++);
            this.savedTags.add(tag);
        }
        return tag;
    }

    @Override
    public boolean existsById(long postId) {
        return this.savedTags
                .stream()
                .anyMatch(postEntity -> postEntity.getId() == postId);
    }

    @Override
    public boolean existsByTag(String tag) {
        return false;
    }

    @Override
    public Tag findById(long tagId) {
        return this.savedTags
                .stream()
                .filter(tagEntity -> tagEntity.getId() == tagId)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Tag findByTag(String tagString) {
        return null;
    }

    @Override
    public void deleteById(long tagId) {
        this.savedTags.removeIf(tagEntity -> tagEntity.getId() == tagId);
    }
}
