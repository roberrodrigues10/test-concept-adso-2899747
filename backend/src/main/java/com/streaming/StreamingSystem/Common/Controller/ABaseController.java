package com.streaming.StreamingSystem.Common.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.streaming.StreamingSystem.Common.DTO.ApiResponseDto;
import com.streaming.StreamingSystem.Common.Entity.ABaseEntity;
import com.streaming.StreamingSystem.Common.Service.ABaseService;

/**
 * Abstract base controller providing common CRUD endpoints for entities.
 * 
 * @param <T> The type of entity extending ABaseEntity.
 * @param <ID> The type of the entity's ID.
 * @param <RequestDto> The type of the request DTO.
 * @param <ResponseDto> The type of the response DTO.
 * @param <S> The type of service extending ABaseService for the entity.
 */
public abstract class ABaseController<T extends ABaseEntity, ID, RequestDto, ResponseDto, S extends ABaseService<T, ID, RequestDto, ResponseDto>> {

    protected S service;

    /**
     * Constructor for ABaseController.
     * 
     * @param service The service for the entity.
     */
    protected ABaseController(S service) {
        this.service = service;
    }

    /**
     * Retrieves all entities with state set to true.
     * 
     * @return A ResponseEntity containing ApiResponseDto with list of response DTOs if
     *         successful, or error message if unsuccessful.
     */
    @GetMapping
    public ResponseEntity<ApiResponseDto<List<ResponseDto>>> findAll() {
        try {
            List<ResponseDto> responseDtos = service.findAllDto();
            return ResponseEntity.ok(new ApiResponseDto<List<ResponseDto>>("Datos obtenidos", responseDtos, true));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ApiResponseDto<List<ResponseDto>>(e.getMessage(), null, false));
        }
    }

    /**
     * Retrieves an entity by its ID.
     * 
     * @param id The ID of the entity to retrieve.
     * @return A ResponseEntity containing ApiResponseDto with the response DTO if found,
     *         or error message if not found.
     */
    @GetMapping("{id}")
    public ResponseEntity<ApiResponseDto<ResponseDto>> findById(@PathVariable ID id) {
        try {
            ResponseDto responseDto = service.findByIdDto(id);
            return ResponseEntity.ok(new ApiResponseDto<ResponseDto>("Registro encontrado", responseDto, true));
        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ApiResponseDto<ResponseDto>(e.getMessage(), null, false));
        }
    }

    /**
     * Creates a new entity from a request DTO.
     * 
     * @param requestDto The request DTO to create the entity.
     * @return A ResponseEntity containing ApiResponseDto with the response DTO if
     *         successful, or error message if unsuccessful.
     */
    @PostMapping
    public ResponseEntity<ApiResponseDto<ResponseDto>> create(@RequestBody RequestDto requestDto) {
        try {
            ResponseDto responseDto = service.create(requestDto);
            return ResponseEntity.ok(new ApiResponseDto<ResponseDto>("Datos guardados", responseDto, true));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ApiResponseDto<ResponseDto>(e.getMessage(), null, false));
        }
    }

    /**
     * Updates an existing entity by its ID.
     * 
     * @param id     The ID of the entity to update.
     * @param requestDto The request DTO with updated values.
     * @return A ResponseEntity containing ApiResponseDto with the response DTO if
     *         successful, or error message if unsuccessful.
     */
    @PutMapping("{id}")
    public ResponseEntity<ApiResponseDto<ResponseDto>> update(@PathVariable ID id, @RequestBody RequestDto requestDto) {
        try {
            ResponseDto responseDto = service.update(id, requestDto);
            return ResponseEntity.ok(new ApiResponseDto<ResponseDto>("Datos actualizados", responseDto, true));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ApiResponseDto<ResponseDto>(e.getMessage(), null, false));
        }
    }

    /**
     * Deletes an entity by its ID.
     * 
     * @param id The ID of the entity to delete.
     * @return A ResponseEntity containing ApiResponseDto with success message if
     *         successful, or error message if unsuccessful.
     */
    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponseDto<Void>> delete(@PathVariable ID id) {
        try {
            service.delete((String) id);
            return ResponseEntity.ok(new ApiResponseDto<Void>("Registro eliminado", null, true));
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(new ApiResponseDto<Void>(e.getMessage(), null, false));
        }
    }
}