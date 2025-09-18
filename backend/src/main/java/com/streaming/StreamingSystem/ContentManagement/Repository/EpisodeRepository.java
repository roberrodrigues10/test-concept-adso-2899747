package com.streaming.StreamingSystem.ContentManagement.Repository;

import com.streaming.StreamingSystem.ContentManagement.Entity.Episode;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EpisodeRepository extends IBaseRepository<Episode, String> {
}
