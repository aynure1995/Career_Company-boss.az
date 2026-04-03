package org.example.career_company.service;



import org.example.career_company.dto.request.TrainingRequestDto;
import org.example.career_company.dto.response.TrainingResponseDto;
import org.example.career_company.entity.Training;
import org.example.career_company.repository.TrainingRepository;
import org.example.career_company.service.concrete.TrainingServiceImpl;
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
class TrainingServiceImplTest {

    @Mock
    private TrainingRepository trainingRepository;

    @InjectMocks
    private TrainingServiceImpl trainingService;

    private Training training;
    private TrainingRequestDto requestDto;

    @BeforeEach
    void setUp() {
        training = new Training();
        training.setId(1L);
        training.setTitle("Java Spring Boot");
        training.setProvider("Udemy");

        requestDto = new TrainingRequestDto();
        requestDto.setTitle("Java Spring Boot");
        requestDto.setProvider("Udemy");
        requestDto.setDuration(40);
    }

    @Test
    @DisplayName("Should create training successfully")
    void createTraining_Success() {
        // Given
        when(trainingRepository.save(any(Training.class))).thenReturn(training);

        // Act
        TrainingResponseDto result = trainingService.createTraining(requestDto);

        // Assert
        assertNotNull(result);
        assertEquals("Java Spring Boot", result.getTitle());
        verify(trainingRepository, times(1)).save(any());
    }

    @Test
    @DisplayName("Should return all trainings")
    void getAllTrainings_Success() {
        // Given
        when(trainingRepository.findAll()).thenReturn(List.of(training));

        // Act
        List<TrainingResponseDto> result = trainingService.getAllTrainings();

        // Assert
        assertEquals(1, result.size());
        assertEquals("Java Spring Boot", result.get(0).getTitle());
        verify(trainingRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return training by ID")
    void getTrainingById_Success() {
        // Given
        when(trainingRepository.findById(1L)).thenReturn(Optional.of(training));

        // Act
        TrainingResponseDto result = trainingService.getTrainingById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(trainingRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw exception when training not found by ID")
    void getTrainingById_NotFound_ThrowsException() {
        // Given
        when(trainingRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> trainingService.getTrainingById(99L));

        assertEquals("Training not found!", exception.getMessage());
    }

    @Test
    @DisplayName("Should update training successfully")
    void updateTraining_Success() {
        // Given
        TrainingRequestDto updateRequest = new TrainingRequestDto();
        updateRequest.setTitle("Advanced Java");
        updateRequest.setDuration(60);

        when(trainingRepository.findById(1L)).thenReturn(Optional.of(training));
        when(trainingRepository.save(any(Training.class))).thenReturn(training);

        // Act
        TrainingResponseDto result = trainingService.updateTraining(1L, updateRequest);

        // Assert
        assertNotNull(result);
        verify(trainingRepository).save(argThat(t -> t.getTitle().equals("Advanced Java")));
        verify(trainingRepository).save(argThat(t -> t.getDuration() == 60));
    }

    @Test
    @DisplayName("Should delete training successfully")
    void deleteTraining_Success() {
        // Given
        Long id = 1L;
        doNothing().when(trainingRepository).deleteById(id);

        // Act
        trainingService.deleteTraining(id);

        // Assert
        verify(trainingRepository, times(1)).deleteById(id);
    }
}
