package com.streaming.StreamingSystem.ContentLibrary.Repository;

import com.streaming.StreamingSystem.ContentLibrary.Entity.Rating;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RatingRepository extends IBaseRepository<Rating, String> {
}
