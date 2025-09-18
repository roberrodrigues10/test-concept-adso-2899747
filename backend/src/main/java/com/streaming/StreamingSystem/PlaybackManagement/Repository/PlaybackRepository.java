package com.streaming.StreamingSystem.PlaybackManagement.Repository;

import com.streaming.StreamingSystem.PlaybackManagement.Entity.Playback;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PlaybackRepository extends IBaseRepository<Playback, String> {
}
