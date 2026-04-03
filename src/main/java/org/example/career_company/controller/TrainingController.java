package org.example.career_company.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.TrainingService;
import org.example.career_company.dto.request.TrainingRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.TrainingResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/trainings")
@Slf4j
@Tag(name = "Trainings", description = "Training operations")
public class TrainingController {

    private final TrainingService trainingService;


    public TrainingController(TrainingService trainingService) {
        this.trainingService = trainingService;
    }

    @Operation(summary = "Create a new training")
    @PostMapping
    public ResponseEntity<BaseResponseDto<TrainingResponseDto>> createTraining(
            @Valid @RequestBody TrainingRequestDto dto) {

        log.info("Yeni təlim yaradılır: {}", dto.getTitle());
        TrainingResponseDto result = trainingService.createTraining(dto);

        BaseResponseDto<TrainingResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Training successfully created");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all trainings")
    @GetMapping
    public ResponseEntity<BaseResponseDto<List<TrainingResponseDto>>> getAllTrainings() {
        log.info("Bütün təlimlər siyahısı sorğulanır");
        List<TrainingResponseDto> result = trainingService.getAllTrainings();

        BaseResponseDto<List<TrainingResponseDto>> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("All trainings fetched successfully");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get training by ID")
    @GetMapping("/{id}")
    public ResponseEntity<BaseResponseDto<TrainingResponseDto>> getTrainingById(@PathVariable Long id) {
        log.info("Təlim sorğulanır, ID: {}", id);
        TrainingResponseDto result = trainingService.getTrainingById(id);

        BaseResponseDto<TrainingResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Training found");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update training")
    @PutMapping("/{id}")
    public ResponseEntity<BaseResponseDto<TrainingResponseDto>> updateTraining(
            @PathVariable Long id,
            @Valid @RequestBody TrainingRequestDto dto) {

        log.info("Təlim yenilənir, ID: {}", id);
        TrainingResponseDto result = trainingService.updateTraining(id, dto);

        BaseResponseDto<TrainingResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Training successfully updated");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete training")
    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponseDto<Void>> deleteTraining(@PathVariable Long id) {
        log.warn("Təlim silinir, ID: {}", id);
        trainingService.deleteTraining(id);

        BaseResponseDto<Void> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Training successfully deleted");
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }
}
