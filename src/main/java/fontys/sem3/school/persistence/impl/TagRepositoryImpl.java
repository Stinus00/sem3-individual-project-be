package fontys.sem3.school.persistence.impl;

import fontys.sem3.school.business.exception.InvalidPostException;
import fontys.sem3.school.domain.Tag;
import fontys.sem3.school.persistence.TagRepository;
import fontys.sem3.school.persistence.impl.jpa.TagRepositoryJPA;
import fontys.sem3.school.persistence.impl.jpa.converters.TagEntityConverter;
import fontys.sem3.school.persistence.impl.jpa.entity.TagEntity;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class TagRepositoryImpl implements TagRepository {
    private final TagRepositoryJPA tagRepositoryJPA;

    public TagRepositoryImpl(TagRepositoryJPA tagRepositoryJPA) {
        this.tagRepositoryJPA = tagRepositoryJPA;
    }

    @Override
    public List<Tag> findAll() {
        List<TagEntity> tagEntities = tagRepositoryJPA.findAll();
        List<Tag> tags = new ArrayList<>();
        for(TagEntity tagEntity : tagEntities) {
            tags.add(TagEntityConverter.convert(tagEntity));
        }


        return tags;
    }

    @Override
    public long count() {
        return tagRepositoryJPA.count();
    }

    @Override
    public Tag save(Tag tag) {
        tagRepositoryJPA.save(TagEntityConverter.convert(tag));
        System.out.println("Saved Tag");
        return tag;
    }

    @Override
    public boolean existsById(long userId) {
        return tagRepositoryJPA.existsById(userId);
    }

    @Override
    public boolean existsByTag(String tag) {
        return tagRepositoryJPA.existsByTag(tag);
    }

    @Override
    public Tag findById(long tagId) {

        Optional<TagEntity> tagEntityOptional = tagRepositoryJPA.findById(tagId);

        if(tagEntityOptional.isEmpty()) {
            throw new InvalidPostException("" + tagId);
        }

        TagEntity tagEntity = tagEntityOptional.get();
        return TagEntityConverter.convert(tagEntity);
    }

    @Override
    public Tag findByTag(String tagString) {
        if(tagRepositoryJPA.findByTag(tagString) == null)
            return null;
        return TagEntityConverter.convert(tagRepositoryJPA.findByTag(tagString));
    }

    @Override
    public void deleteById(long tagId) {
        tagRepositoryJPA.deleteById(tagId);
    }
}
