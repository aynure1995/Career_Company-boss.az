package org.example.career_company.service.concrete;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.TrainingService;
import org.example.career_company.dto.request.TrainingRequestDto;
import org.example.career_company.dto.response.TrainingResponseDto;
import org.example.career_company.mapper.TrainingMapper;
import org.example.career_company.entity.Training;
import org.example.career_company.repository.TrainingRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class TrainingServiceImpl implements TrainingService {

    private final TrainingRepository trainingRepository;

    @Override
    public TrainingResponseDto createTraining(TrainingRequestDto dto) {
        Training training = TrainingMapper.toEntity(dto);
        Training saved = trainingRepository.save(training);
        log.info("New training created: {}", saved.getTitle());
        return TrainingMapper.toResponse(saved);
    }

    @Override
    public List<TrainingResponseDto> getAllTrainings() {
        log.info("All trainings listed");
        return trainingRepository.findAll()
                .stream()
                .map(TrainingMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public TrainingResponseDto getTrainingById(Long id) {
        log.info("Training is being searched by id: {}", id);
        Training training = trainingRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Training not found: {}", id);
                    return new RuntimeException("Training not found!");
                });
        return TrainingMapper.toResponse(training);
    }

    @Override
    public TrainingResponseDto updateTraining(Long id, TrainingRequestDto dto) {
        log.info("Training is being updated: {}", id);
        Training existing = trainingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Training not found!"));

        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setProvider(dto.getProvider());
        existing.setDuration(dto.getDuration());
        existing.setLevel(dto.getLevel());
        existing.setRelatedSkills(dto.getRelatedSkills());

        Training saved = trainingRepository.save(existing);
        log.info("Training updated successfully: {}", saved.getId());
        return TrainingMapper.toResponse(saved);
    }

    @Override
    public void deleteTraining(Long id) {
        log.warn("Training is being deleted: {}", id);
        trainingRepository.deleteById(id);
    }
}
