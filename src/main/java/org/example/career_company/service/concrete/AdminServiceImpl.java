package org.example.career_company.service.concrete;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.career_company.dto.request.AdminRequestDto;
import org.example.career_company.dto.response.AdminResponseDto;
import org.example.career_company.mapper.AdminMapper;
import org.example.career_company.entity.Admin;
import org.example.career_company.repository.AdminRepository;
import org.example.career_company.service.abstrac.AdminService;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class AdminServiceImpl implements AdminService {

    private final AdminRepository adminRepository;
    @Override
    public AdminResponseDto createAdmin(AdminRequestDto dto) {
        Admin admin = AdminMapper.toAdmin(dto);
        Admin saved = adminRepository.save(admin);
        log.info("New admin created: {}", saved.getUsername());
        return AdminMapper.toResponseDto(saved);
    }

    @Override
    public List<AdminResponseDto> getAllAdmins() {
        log.info("Listing all admins");
        return adminRepository.findAll()
                .stream()
                .map(AdminMapper::toResponseDto)
                .toList();
    }

    @Override
    public AdminResponseDto getAdminById(Long id) {
        log.info("Searching for admin by ID: {}", id);
        Admin admin = adminRepository.findById(id)
                .orElseThrow(() -> {
                    log.error("Admin not found for ID: {}", id);
                    return new RuntimeException("Admin not found!");
                });
        return AdminMapper.toResponseDto(admin);
    }
    @Override
    public AdminResponseDto updateAdmin(Long id, AdminRequestDto dto) { // BURANI DƏYİŞİN
        log.info("Updating admin with ID: {}", id);
        Admin existing = adminRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Admin not found!"));

        existing.setUsername(dto.getUsername());
        existing.setEmail(dto.getEmail());
        if(dto.getPassword() != null) {
            existing.setPassword(dto.getPassword());
        }

        existing.setCanManageUsers(dto.getCanManageUsers());
        existing.setCanManageCompanies(dto.getCanManageCompanies());
        existing.setCanManageVacancies(dto.getCanManageVacancies());
        existing.setCanModerateQuestions(dto.getCanModerateQuestions());

        Admin saved = adminRepository.save(existing);
        log.info("Admin updated successfully: {}", saved.getId());
        return AdminMapper.toResponseDto(saved);
    }

    @Override
    public void deleteAdmin(Long id) {
        log.warn("Deleting admin with ID: {}", id);
        adminRepository.deleteById(id);
    }


}
