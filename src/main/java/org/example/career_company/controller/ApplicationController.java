package org.example.career_company.controller;



import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.service.abstrac.ApplicationService;
import org.example.career_company.enums.ApplicationStatus;
import org.example.career_company.dto.request.ApplicationRequestDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/applications")
@RequiredArgsConstructor
@Slf4j
public class ApplicationController {

    private final ApplicationService applicationService;


    @PostMapping("/apply")
    public ResponseEntity<String> applyToJob(@RequestBody ApplicationRequestDto dto) {
        log.info("New application request for user: {} to vacancy: {}", dto.getUserId(), dto.getVacancyId());
        String response = applicationService.applyToJob(dto.getUserId(), dto.getVacancyId());
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Void> updateStatus(
            @PathVariable Long id,
            @RequestParam ApplicationStatus status) {
        log.info("Updating status for application id: {} to {}", id, status);
        applicationService.updateStatus(id, status);
        return ResponseEntity.ok().build();
    }
}
