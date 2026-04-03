package org.example.career_company.controller;



import org.example.career_company.dto.request.TrainingRequestDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.dto.response.TrainingResponseDto;
import org.example.career_company.service.abstrac.TrainingService;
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
class TrainingControllerTest {

    @Mock
    private TrainingService trainingService;

    @InjectMocks
    private TrainingController trainingController;

    @Test
    @DisplayName("Should create training successfully")
    void createTraining_Success() {
        // Given
        TrainingRequestDto requestDto = new TrainingRequestDto();
        requestDto.setTitle("Java Spring Boot");

        TrainingResponseDto responseDto = new TrainingResponseDto();
        responseDto.setTitle("Java Spring Boot");

        when(trainingService.createTraining(any(TrainingRequestDto.class))).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<TrainingResponseDto>> response =
                trainingController.createTraining(requestDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("Training successfully created", response.getBody().getMessage());
        assertEquals("Java Spring Boot", response.getBody().getData().getTitle());
        verify(trainingService, times(1)).createTraining(any());
    }

    @Test
    @DisplayName("Should get all trainings successfully")
    void getAllTrainings_Success() {
        // Given
        when(trainingService.getAllTrainings()).thenReturn(List.of(new TrainingResponseDto()));

        // Act
        ResponseEntity<BaseResponseDto<List<TrainingResponseDto>>> response =
                trainingController.getAllTrainings();

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("All trainings fetched successfully", response.getBody().getMessage());
        assertFalse(response.getBody().getData().isEmpty());
    }

    @Test
    @DisplayName("Should get training by ID successfully")
    void getTrainingById_Success() {
        // Given
        Long trainingId = 1L;
        TrainingResponseDto responseDto = new TrainingResponseDto();
        responseDto.setId(trainingId);

        when(trainingService.getTrainingById(trainingId)).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<TrainingResponseDto>> response =
                trainingController.getTrainingById(trainingId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(trainingId, response.getBody().getData().getId());
        assertEquals("Training found", response.getBody().getMessage());
    }

    @Test
    @DisplayName("Should update training successfully")
    void updateTraining_Success() {
        // Given
        Long trainingId = 1L;
        TrainingRequestDto updateDto = new TrainingRequestDto();
        updateDto.setTitle("Updated Title");

        TrainingResponseDto responseDto = new TrainingResponseDto();
        responseDto.setTitle("Updated Title");

        when(trainingService.updateTraining(eq(trainingId), any())).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<TrainingResponseDto>> response =
                trainingController.updateTraining(trainingId, updateDto);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals("Updated Title", response.getBody().getData().getTitle());
        assertEquals("Training successfully updated", response.getBody().getMessage());
    }

    @Test
    @DisplayName("Should delete training successfully")
    void deleteTraining_Success() {
        // Given
        Long trainingId = 1L;
        doNothing().when(trainingService).deleteTraining(trainingId);

        // Act
        ResponseEntity<BaseResponseDto<Void>> response = trainingController.deleteTraining(trainingId);

        // Assert
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("Training successfully deleted", response.getBody().getMessage());
        verify(trainingService, times(1)).deleteTraining(trainingId);
    }

    @Test
    @DisplayName("Should throw exception when training ID not found")
    void getTrainingById_NotFound_Exception() {
        // Given
        Long id = 99L;
        when(trainingService.getTrainingById(id)).thenThrow(new RuntimeException("Training not found"));

        // Act & Assert
        assertThrows(RuntimeException.class, () -> trainingController.getTrainingById(id));
    }
}
