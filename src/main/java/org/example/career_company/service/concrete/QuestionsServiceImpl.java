package org.example.career_company.service.concrete;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.QuestionsService;
import org.example.career_company.dto.request.QuestionsRequestDto;
import org.example.career_company.dto.response.QuestionsResponseDto;
import org.example.career_company.mapper.QuestionsMapper;
import org.example.career_company.entity.Questions;
import org.example.career_company.entity.User;
import org.example.career_company.repository.QuestionsRepository;
import org.example.career_company.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class QuestionsServiceImpl implements QuestionsService {

    private final QuestionsRepository questionsRepository;
    private final UserRepository userRepository;

    @Override
    public QuestionsResponseDto createQuestion(Long userId, QuestionsRequestDto dto) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> {
                    log.error("User not found: {}", userId);
                    return new RuntimeException("User not found!");
                });

        Questions question = QuestionsMapper.toEntity(dto, user);
        Questions saved = questionsRepository.save(question);

        log.info("New question created by: {}", user.getUsername());
        return QuestionsMapper.toResponse(saved);
    }

    @Override
    public List<QuestionsResponseDto> getAllQuestions() {
        log.info("All questions listed");
        return questionsRepository.findAll()
                .stream()
                .map(QuestionsMapper::toResponse)
                .toList();
    }

    @Override
    public List<QuestionsResponseDto> getQuestionsByUser(Long userId) {
        log.info("Questions listed for user: {}", userId);
        return questionsRepository.findByUserId(userId)
                .stream()
                .map(QuestionsMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionsResponseDto getQuestionById(Long id) {
        log.info("Question is being searched by id: {}", id);
        Questions question = questionsRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Question not found: {}", id);
                    return new RuntimeException("Question not found!");
                });
        return QuestionsMapper.toResponse(question);
    }

    @Override
    public QuestionsResponseDto updateQuestion(Long id, QuestionsRequestDto dto) {
        log.info("Question is being updated: {}", id);
        Questions existing = questionsRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found!"));

        existing.setContent(dto.getContent());

        Questions saved = questionsRepository.save(existing);
        log.info("Question updated successfully: {}", saved.getId());
        return QuestionsMapper.toResponse(saved);
    }

    @Override
    public void deleteQuestion(Long id) {
        log.warn("Question is being deleted: {}", id);
        questionsRepository.deleteById(id);
    }
}
