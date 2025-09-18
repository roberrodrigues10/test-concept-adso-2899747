package com.streaming.StreamingSystem.ContentCategories.Repository;

import com.streaming.StreamingSystem.ContentCategories.Entity.Category;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends IBaseRepository<Category, String> {
}
