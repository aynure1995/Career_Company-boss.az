package org.example.career_company.mapper;


import org.example.career_company.dto.request.TrainingRequestDto;
import org.example.career_company.dto.response.TrainingResponseDto;
import org.example.career_company.entity.Training;
import org.springframework.stereotype.Component;

@Component
public class TrainingMapper {
    public static TrainingResponseDto toResponse(Training training) {
        TrainingResponseDto trainingResponseDto = new TrainingResponseDto();
        trainingResponseDto.setId(training.getId());
        trainingResponseDto.setTitle(training.getTitle());
        trainingResponseDto.setDescription(training.getDescription());
        trainingResponseDto.setProvider(training.getProvider());
        trainingResponseDto.setDuration(training.getDuration());
        trainingResponseDto.setLevel(training.getLevel());
        trainingResponseDto.setRelatedSkills(training.getRelatedSkills());
        return trainingResponseDto;
    }

    public static Training toEntity(TrainingRequestDto dto) {
        Training training = new Training();
        training.setTitle(dto.getTitle());
        training.setDescription(dto.getDescription());
        training.setProvider(dto.getProvider());
        training.setDuration(dto.getDuration());
        training.setLevel(dto.getLevel());
        training.setRelatedSkills(dto.getRelatedSkills());
        return training;
    }

}
