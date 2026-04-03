package org.example.career_company.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.QuestionsService;
import org.example.career_company.dto.request.QuestionsRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.QuestionsResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/questions")
@Slf4j
@Tag(name = "Questions", description = "User questions operations")
public class QuestionsController {

    private final QuestionsService questionsService;

    public QuestionsController(QuestionsService questionsService) {
        this.questionsService = questionsService;
    }

    @Operation(summary = "Create a new question")
    @PostMapping("/user/{userId}")
    public ResponseEntity<BaseResponseDto<QuestionsResponseDto>> createQuestion(
            @PathVariable Long userId,
            @Valid @RequestBody QuestionsRequestDto dto) {

        log.info("Yeni sual yaradılır. İstifadəçi ID: {}", userId);
        QuestionsResponseDto result = questionsService.createQuestion(userId, dto);

        BaseResponseDto<QuestionsResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Question successfully created");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get all questions")
    @GetMapping
    public ResponseEntity<BaseResponseDto<List<QuestionsResponseDto>>> getAllQuestions() {
        log.info("Bütün suallar siyahısı sorğulanır");
        List<QuestionsResponseDto> result = questionsService.getAllQuestions();

        BaseResponseDto<List<QuestionsResponseDto>> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("All questions fetched successfully");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get questions by user ID")
    @GetMapping("/user/{userId}")
    public ResponseEntity<BaseResponseDto<List<QuestionsResponseDto>>> getQuestionsByUser(@PathVariable Long userId) {
        log.info("İstifadəçi üçün suallar sorğulanır, User ID: {}", userId);
        List<QuestionsResponseDto> result = questionsService.getQuestionsByUser(userId);

        BaseResponseDto<List<QuestionsResponseDto>> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Questions fetched for user");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get question by ID")
    @GetMapping("/{id}")
    public ResponseEntity<BaseResponseDto<QuestionsResponseDto>> getQuestionById(@PathVariable Long id) {
        log.info("Sual sorğulanır, ID: {}", id);
        QuestionsResponseDto result = questionsService.getQuestionById(id);

        BaseResponseDto<QuestionsResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Question found");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Update question")
    @PutMapping("/{id}")
    public ResponseEntity<BaseResponseDto<QuestionsResponseDto>> updateQuestion(
            @PathVariable Long id,
            @Valid @RequestBody QuestionsRequestDto dto) {

        log.info("Sual yenilənir, ID: {}", id);
        QuestionsResponseDto result = questionsService.updateQuestion(id, dto);

        BaseResponseDto<QuestionsResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Question successfully updated");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Delete question")
    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponseDto<Void>> deleteQuestion(@PathVariable Long id) {
        log.warn("Sual silinir, ID: {}", id);
        questionsService.deleteQuestion(id);

        BaseResponseDto<Void> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Question successfully deleted");
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }
}
