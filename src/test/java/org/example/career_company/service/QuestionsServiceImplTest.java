package org.example.career_company.service;


import org.example.career_company.dto.request.QuestionsRequestDto;
import org.example.career_company.dto.response.QuestionsResponseDto;
import org.example.career_company.entity.Questions;
import org.example.career_company.entity.User;
import org.example.career_company.repository.QuestionsRepository;
import org.example.career_company.repository.UserRepository;
import org.example.career_company.service.concrete.QuestionsServiceImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class QuestionsServiceImplTest {

    @Mock
    private QuestionsRepository questionsRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private QuestionsServiceImpl questionsService;

    private User user;
    private Questions question;
    private QuestionsRequestDto requestDto;

    @BeforeEach
    void setUp() {
        user = new User();
        user.setId(1L);
        user.setUsername("test_user");

        question = new Questions();
        question.setId(10L);
        question.setContent("Java nədir?");
        question.setUser(user);

        requestDto = new QuestionsRequestDto();
        requestDto.setContent("Java nədir?");
    }

    @Test
    @DisplayName("Should create question successfully")
    void createQuestion_Success() {
        // Given
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(questionsRepository.save(any(Questions.class))).thenReturn(question);

        // Act
        QuestionsResponseDto result = questionsService.createQuestion(1L, requestDto);

        // Assert
        assertNotNull(result);
        assertEquals("Java nədir?", result.getContent());
        verify(userRepository, times(1)).findById(1L);
        verify(questionsRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should throw exception when user not found during question creation")
    void createQuestion_UserNotFound_ThrowsException() {
        // Given
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        assertThrows(RuntimeException.class, () -> questionsService.createQuestion(99L, requestDto));
        verify(questionsRepository, never()).save(any());
    }

    @Test
    @DisplayName("Should return all questions")
    void getAllQuestions_Success() {
        // Given
        when(questionsRepository.findAll()).thenReturn(List.of(question));

        // Act
        List<QuestionsResponseDto> result = questionsService.getAllQuestions();

        // Assert
        assertFalse(result.isEmpty());
        assertEquals(1, result.size());
    }

    @Test
    @DisplayName("Should return questions by user ID")
    void getQuestionsByUser_Success() {
        // Given
        when(questionsRepository.findByUserId(1L)).thenReturn(List.of(question));

        // Act
        List<QuestionsResponseDto> result = questionsService.getQuestionsByUser(1L);

        // Assert
        assertEquals(1, result.size());
        verify(questionsRepository, times(1)).findByUserId(1L);
    }

    @Test
    @DisplayName("Should update question successfully")
    void updateQuestion_Success() {
        // Given
        QuestionsRequestDto updateDto = new QuestionsRequestDto();
        updateDto.setContent("Yenilənmiş sual");

        when(questionsRepository.findById(10L)).thenReturn(Optional.of(question));
        when(questionsRepository.save(any(Questions.class))).thenReturn(question);

        // Act
        QuestionsResponseDto result = questionsService.updateQuestion(10L, updateDto);

        // Assert
        assertNotNull(result);
        verify(questionsRepository).save(argThat(q -> q.getContent().equals("Yenilənmiş sual")));
    }

    @Test
    @DisplayName("Should throw exception when question ID not found")
    void getQuestionById_NotFound_ThrowsException() {
        // Given
        when(questionsRepository.findById(500L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> questionsService.getQuestionById(500L));

        assertEquals("Question not found!", exception.getMessage());
    }

    @Test
    @DisplayName("Should delete question by ID")
    void deleteQuestion_Success() {
        // Given
        Long id = 10L;
        doNothing().when(questionsRepository).deleteById(id);

        // Act
        questionsService.deleteQuestion(id);

        // Assert
        verify(questionsRepository, times(1)).deleteById(id);
    }
}
