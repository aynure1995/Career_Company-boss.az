package org.example.career_company.service.abstrac;

import org.example.career_company.dto.request.TrainingRequestDto;
import org.example.career_company.dto.response.TrainingResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface TrainingService {
    TrainingResponseDto createTraining(TrainingRequestDto dto);
    List<TrainingResponseDto> getAllTrainings();
    TrainingResponseDto getTrainingById(Long id);
    TrainingResponseDto updateTraining(Long id, TrainingRequestDto dto);
    void deleteTraining(Long id);
}