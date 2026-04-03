package org.example.career_company.controller;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.dto.request.AdminRequestDto;
import org.example.career_company.service.abstrac.AdminService;
import org.example.career_company.dto.response.AdminResponseDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/admins")
@Slf4j
@Tag(name = "Admins", description = "Admin operations")
@SecurityRequirement(name = "bearerAuth")
public class AdminController {

    private final AdminService adminService;


    public AdminController(AdminService adminService) {
        this.adminService = adminService;
    }


    @Operation(summary = "Create a new admin")
    @PostMapping
    public ResponseEntity<BaseResponseDto<AdminResponseDto>> createAdmin(@Valid @RequestBody AdminRequestDto dto) {
        log.info("Yeni admin yaradılır: {}", dto.getUsername());
        AdminResponseDto result = adminService.createAdmin(dto);

        BaseResponseDto<AdminResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Admin successfully created");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }


    @Operation(summary = "Get all admins")
    @GetMapping
    public ResponseEntity<BaseResponseDto<List<AdminResponseDto>>> getAllAdmins() {
        log.info("Bütün adminlər siyahısı sorğulanır");
        List<AdminResponseDto> result = adminService.getAllAdmins();

        BaseResponseDto<List<AdminResponseDto>> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Admins fetched successfully");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }

    @Operation(summary = "Get admin by ID")
    @GetMapping("/{id}")
    public ResponseEntity<BaseResponseDto<AdminResponseDto>> getAdminById(@PathVariable Long id) {
        AdminResponseDto result = adminService.getAdminById(id);

        BaseResponseDto<AdminResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Admin found");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }
    @Operation(summary = "Update admin information")
    @PutMapping("/{id}")
    public ResponseEntity<BaseResponseDto<AdminResponseDto>> updateAdmin(
            @PathVariable Long id,
            @Valid @RequestBody AdminRequestDto dto) {

        log.info("Admin yenilənir: {}", id);
        AdminResponseDto result = adminService.updateAdmin(id, dto);

        BaseResponseDto<AdminResponseDto> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Admin successfully updated");
        response.setData(result);
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }
    @Operation(summary = "Delete admin")
    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponseDto<Void>> deleteAdmin(@PathVariable Long id) {
        adminService.deleteAdmin(id);

        BaseResponseDto<Void> response = new BaseResponseDto<>();
        response.setSuccess(true);
        response.setMessage("Admin successfully deleted");
        response.setTimestamp(LocalDateTime.now());

        return ResponseEntity.ok(response);
    }
}
