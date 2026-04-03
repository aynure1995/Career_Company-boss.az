package org.example.career_company.controller;



import org.example.career_company.dto.request.QuestionsRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.QuestionsResponseDto;
import org.example.career_company.service.abstrac.QuestionsService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QuestionsControllerTest {

    @Mock
    private QuestionsService questionsService;

    @InjectMocks
    private QuestionsController questionsController;

    @Test
    @DisplayName("Should create question successfully")
    void createQuestion_Success() {
        // Given
        Long userId = 1L;
        QuestionsRequestDto requestDto = new QuestionsRequestDto();
        requestDto.setContent("Java-da Interface nədir?");

        QuestionsResponseDto responseDto = new QuestionsResponseDto();
        responseDto.setContent("Java-da Interface nədir?");

        when(questionsService.createQuestion(eq(userId), any())).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<QuestionsResponseDto>> response =
                questionsController.createQuestion(userId, requestDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("Question successfully created", response.getBody().getMessage());
        assertEquals("Java-da Interface nədir?", response.getBody().getData().getContent());
    }

    @Test
    @DisplayName("Should get all questions successfully")
    void getAllQuestions_Success() {
        // Given
        when(questionsService.getAllQuestions()).thenReturn(List.of(new QuestionsResponseDto()));

        // Act
        ResponseEntity<BaseResponseDto<List<QuestionsResponseDto>>> response =
                questionsController.getAllQuestions();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("All questions fetched successfully", response.getBody().getMessage());
        assertFalse(response.getBody().getData().isEmpty());
    }

    @Test
    @DisplayName("Should get questions by user ID")
    void getQuestionsByUser_Success() {
        // Given
        Long userId = 5L;
        when(questionsService.getQuestionsByUser(userId)).thenReturn(List.of(new QuestionsResponseDto()));

        // Act
        ResponseEntity<BaseResponseDto<List<QuestionsResponseDto>>> response =
                questionsController.getQuestionsByUser(userId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Questions fetched for user", response.getBody().getMessage());
        verify(questionsService, times(1)).getQuestionsByUser(userId);
    }

    @Test
    @DisplayName("Should update question successfully")
    void updateQuestion_Success() {
        // Given
        Long questionId = 10L;
        QuestionsRequestDto updateDto = new QuestionsRequestDto();
        updateDto.setContent("Yenilənmiş sual mətni");

        QuestionsResponseDto responseDto = new QuestionsResponseDto();
        responseDto.setContent("Yenilənmiş sual mətni");

        when(questionsService.updateQuestion(eq(questionId), any())).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<QuestionsResponseDto>> response =
                questionsController.updateQuestion(questionId, updateDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Yenilənmiş sual mətni", response.getBody().getData().getContent());
        assertEquals("Question successfully updated", response.getBody().getMessage());
    }

    @Test
    @DisplayName("Should delete question successfully")
    void deleteQuestion_Success() {
        // Given
        Long questionId = 10L;
        doNothing().when(questionsService).deleteQuestion(questionId);

        // Act
        ResponseEntity<BaseResponseDto<Void>> response = questionsController.deleteQuestion(questionId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("Question successfully deleted", response.getBody().getMessage());
        verify(questionsService, times(1)).deleteQuestion(questionId);
    }

    @Test
    @DisplayName("Should throw exception when question ID not found")
    void getQuestionById_NotFound_Exception() {
        // Given
        Long id = 999L;
        when(questionsService.getQuestionById(id)).thenThrow(new RuntimeException("Question not found"));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> questionsController.getQuestionById(id));
    }
}
