package org.example.career_company.service.abstrac;


import org.example.career_company.dto.request.QuestionsRequestDto;
import org.example.career_company.dto.response.QuestionsResponseDto;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public interface QuestionsService {
    QuestionsResponseDto createQuestion(Long userId, QuestionsRequestDto dto);

    List<QuestionsResponseDto> getAllQuestions();

    List<QuestionsResponseDto> getQuestionsByUser(Long userId);

    QuestionsResponseDto getQuestionById(Long id);

    QuestionsResponseDto updateQuestion(Long id, QuestionsRequestDto dto);

    void deleteQuestion(Long id);
}