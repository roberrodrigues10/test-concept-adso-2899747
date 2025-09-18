package com.streaming.StreamingSystem.Common.IRepository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;

public interface IBaseRepository <T extends ABaseEntity, ID> extends JpaRepository<T, ID>{
    // Métodos comunes para repositorios
}