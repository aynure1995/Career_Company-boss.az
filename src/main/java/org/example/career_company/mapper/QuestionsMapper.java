package org.example.career_company.mapper;

import org.example.career_company.dto.request.QuestionsRequestDto;
import org.example.career_company.dto.response.QuestionsResponseDto;
import org.example.career_company.entity.Questions;
import org.example.career_company.entity.User;
import org.springframework.stereotype.Component;

@Component
public class QuestionsMapper {

    public static QuestionsResponseDto toResponse(Questions question) {
        QuestionsResponseDto questionsResponseDto = new QuestionsResponseDto();
        questionsResponseDto.setId(question.getId());
        questionsResponseDto.setContent(question.getContent());
        questionsResponseDto.setUsername(question.getUser().getUsername());
        questionsResponseDto.setEmail(question.getUser().getEmail());
        return questionsResponseDto;
    }

    public static Questions toEntity(QuestionsRequestDto dto, User user) {
        Questions question = new Questions();
        question.setContent(dto.getContent());
        question.setUser(user);
        return question;
    }
}
