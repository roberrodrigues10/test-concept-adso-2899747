package com.streaming.StreamingSystem.Common.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.BeanUtils;

import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;
import com.streaming.StreamingSystem.Common.IRepository.IBaseRepository;

/**
 * Abstract base service providing common CRUD operations for entities.
 * 
 * @param <T> The type of entity extending ABaseEntity.
 * @param <ID> The type of the entity's ID.
 * @param <RequestDto> The type of the request DTO.
 * @param <ResponseDto> The type of the response DTO.
 */
abstract public class ABaseService<T extends ABaseEntity, ID, RequestDto, ResponseDto> {

    /**
     * Retrieves the repository associated with the entity.
     * 
     * @return The repository associated with the entity.
     */
    protected abstract IBaseRepository<T, String> getRepository();
    
    /**
     * Converts an entity to a response DTO.
     * 
     * @param entity The entity to convert.
     * @return The response DTO.
     */
    protected abstract ResponseDto convertToResponseDto(T entity);
    
    /**
     * Converts a request DTO to an entity.
     * 
     * @param requestDto The request DTO to convert.
     * @return The entity.
     */
    protected abstract T convertToEntity(RequestDto requestDto);
    
    /**
     * Updates an entity from a request DTO.
     * 
     * @param entity The entity to update.
     * @param requestDto The request DTO with new values.
     */
    protected abstract void updateEntityFromDto(T entity, RequestDto requestDto);

    /**
     * Retrieves all entities.
     * 
     * @return A list of all entities.
     * @throws Exception If an error occurs while retrieving the entities.
     */
    public List<T> all() throws Exception {
        return getRepository().findAll();
    }

    /**
     * Retrieves all entities with state set to true.
     * 
     * @return A list of entities with state set to true.
     * @throws Exception If an error occurs while retrieving the entities.
     */
    public List<T> findByStateTrue() throws Exception {
        return getRepository().findAll();
    }

    /**
     * Retrieves an entity by its ID.
     * 
     * @param id The ID of the entity to retrieve.
     * @return An Optional containing the entity, or empty if not found.
     * @throws Exception If an error occurs while retrieving the entity.
     */
    public Optional<T> findById(String id) throws Exception {
        Optional<T> op = getRepository().findById((String) id);

        if (op.isEmpty()) {
            throw new Exception("Registro no encontrado");
        }
        return op;
    }

    /**
     * Saves an entity.
     * 
     * @param entity The entity to save.
     * @return The saved entity.
     * @throws Exception If an error occurs while saving the entity.
     */
    public T save(T entity) throws Exception {
        try {            
            entity.setId(null); // Dejar que JPA genere automáticamente el UUID
            entity.setStatus(true);
            entity.setCreatedAt(LocalDateTime.now());
            entity.setCreatedBy(UUID.randomUUID().toString());
            return getRepository().save(entity);
        } catch (Exception e) {
            // Captura la excepción
            throw new Exception("Error al guardar la entidad: " + e.getMessage());
        }
    }

    /**
     * Updates an existing entity by its ID.
     * 
     * @param id     The ID of the entity to update.
     * @param entity The updated entity.
     * @throws Exception If an error occurs while updating the entity.
     */
    public void update(String id, T entity) throws Exception {
        Optional<T> op = getRepository().findById((String) id);

        if (op.isEmpty()) {
            throw new Exception("Registro no encontrado");
        } else if (op.get().getDeletedAt() != null) {
            throw new Exception("Registro inhabilitado");
        }

        T entityUpdate = op.get();

        String[] ignoreProperties = { "id", "createdAt", "deletedAt", "createdBy", "deletedBy" };
        BeanUtils.copyProperties(entity, entityUpdate, ignoreProperties);
        entityUpdate.setUpdatedAt(LocalDateTime.now());
        entityUpdate.setUpdatedBy(UUID.randomUUID().toString());
        getRepository().save(entityUpdate);
    }

    /**
     * Deletes an entity by its ID.
     * 
     * @param id The ID of the entity to delete.
     * @throws Exception If an error occurs while deleting the entity.
     */
    public void delete(String id) throws Exception {
        Optional<T> op = getRepository().findById((String) id);

        if (op.isEmpty()) {
            throw new Exception("Registro no encontrado");
        }

        T entityUpdate = op.get();
        entityUpdate.setDeletedAt(LocalDateTime.now());
        entityUpdate.setDeletedBy(UUID.randomUUID().toString()); 

        getRepository().save(entityUpdate);
    }
    
    /**
     * Creates a new entity from a request DTO.
     * 
     * @param requestDto The request DTO.
     * @return The response DTO of the created entity.
     * @throws Exception If an error occurs while creating the entity.
     */
    public ResponseDto create(RequestDto requestDto) throws Exception {
        T entity = convertToEntity(requestDto);
        T savedEntity = save(entity);
        return convertToResponseDto(savedEntity);
    }
    
    /**
     * Updates an entity from a request DTO.
     * 
     * @param id The ID of the entity to update.
     * @param requestDto The request DTO with new values.
     * @return The response DTO of the updated entity.
     * @throws Exception If an error occurs while updating the entity.
     */
    public ResponseDto update(ID id, RequestDto requestDto) throws Exception {
        Optional<T> op = getRepository().findById((String) id);
        
        if (op.isEmpty()) {
            throw new Exception("Registro no encontrado");
        } else if (op.get().getDeletedAt() != null) {
            throw new Exception("Registro inhabilitado");
        }
        
        T entity = op.get();
        updateEntityFromDto(entity, requestDto);
        entity.setUpdatedAt(LocalDateTime.now());
        entity.setUpdatedBy(UUID.randomUUID().toString());
        
        T updatedEntity = getRepository().save(entity);
        return convertToResponseDto(updatedEntity);
    }
    
    /**
     * Retrieves an entity by ID and converts it to response DTO.
     * 
     * @param id The ID of the entity.
     * @return The response DTO.
     * @throws Exception If an error occurs while retrieving the entity.
     */
    public ResponseDto findByIdDto(ID id) throws Exception {
        Optional<T> entity = findById((String) id);
        return convertToResponseDto(entity.get());
    }
    
    /**
     * Retrieves all entities and converts them to response DTOs.
     * 
     * @return A list of response DTOs.
     * @throws Exception If an error occurs while retrieving the entities.
     */
    public List<ResponseDto> findAllDto() throws Exception {
        List<T> entities = all();
        return entities.stream()
                .map(this::convertToResponseDto)
                .toList();
    }
}
