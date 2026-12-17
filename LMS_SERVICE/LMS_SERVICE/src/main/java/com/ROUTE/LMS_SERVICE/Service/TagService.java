package com.ROUTE.LMS_SERVICE.Service;

import com.ROUTE.LMS_SERVICE.Entity.Tag;
import com.ROUTE.LMS_SERVICE.Repository.TagRepo;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;

@Service
@AllArgsConstructor
public class TagService {
    private final TagRepo tagRepo;

    public Set<Tag> addTags(Set<String> tags) {

        Set<Tag> result = new HashSet<>();
        if(tags == null || tags.isEmpty()) {
            return result;
        }
        for(String tag : tags) {
            String name=tag.trim();
            if(name.isEmpty()) {
                continue;
            }

            Tag tagSet= tagRepo.findByNameIgnoreCase(name).orElseGet(
                    ()->{
                        Tag newTag = new Tag();
                        newTag.setName(name);
                      return   tagRepo.save(newTag);
                    }

            );
            result.add(tagSet);


        }
        return result;

    }

}
