package com.streaming.StreamingSystem.ContentManagement.Repository;

import com.streaming.StreamingSystem.ContentManagement.Entity.Serie;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SerieRepository extends IBaseRepository<Serie, String> {
}
