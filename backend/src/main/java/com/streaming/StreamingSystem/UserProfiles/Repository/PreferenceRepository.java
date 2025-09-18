package com.streaming.StreamingSystem.UserProfiles.Repository;

import com.streaming.StreamingSystem.UserProfiles.Entity.Preference;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PreferenceRepository extends IBaseRepository<Preference, String> {
}
