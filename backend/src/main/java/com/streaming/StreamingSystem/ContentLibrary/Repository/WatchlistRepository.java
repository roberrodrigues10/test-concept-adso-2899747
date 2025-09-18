package com.streaming.StreamingSystem.ContentLibrary.Repository;

import com.streaming.StreamingSystem.ContentLibrary.Entity.Watchlist;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WatchlistRepository extends IBaseRepository<Watchlist, String> {
}
