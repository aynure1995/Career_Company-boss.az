package org.example.career_company.service;



import org.example.career_company.dto.request.AdminRequestDto;
import org.example.career_company.dto.response.AdminResponseDto;
import org.example.career_company.entity.Admin;
import org.example.career_company.repository.AdminRepository;
import org.example.career_company.service.concrete.AdminServiceImpl;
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
class AdminServiceImplTest {

    @Mock
    private AdminRepository adminRepository;

    @InjectMocks
    private AdminServiceImpl adminService;

    private Admin admin;
    private AdminResponseDto adminDto;

    @BeforeEach
    void setUp() {
        admin = new Admin();
        admin.setId(1L);
        admin.setUsername("admin_user");
        admin.setEmail("admin@test.com");

        adminDto = new AdminResponseDto();
        adminDto.setId(1L);
        adminDto.setUsername("admin_user");
        adminDto.setEmail("admin@test.com");
    }
    @Test
    @DisplayName("Should create admin successfully")
    void createAdmin_Success() {
        // Given

        AdminRequestDto requestDto = new AdminRequestDto();
        requestDto.setUsername("admin_user");
        requestDto.setPassword("securePass123");
        requestDto.setEmail("admin@example.com");


        Admin adminEntity = new Admin();
        adminEntity.setId(1L);
        adminEntity.setUsername("admin_user");
        adminEntity.setPassword("securePass123");


        when(adminRepository.save(any(Admin.class))).thenReturn(adminEntity);

        // Act
        AdminResponseDto result = adminService.createAdmin(requestDto);

        // Assert
        assertNotNull(result);
        assertEquals("admin_user", result.getUsername());
        verify(adminRepository, times(1)).save(any(Admin.class));
    }
    @Test
    @DisplayName("Should return all admins")
    void getAllAdmins_Success() {
        // Given
        when(adminRepository.findAll()).thenReturn(List.of(admin));

        // Act
        List<AdminResponseDto> result = adminService.getAllAdmins();

        // Assert
        assertEquals(1, result.size());
        assertEquals("admin_user", result.get(0).getUsername());
        verify(adminRepository, times(1)).findAll();
    }

    @Test
    @DisplayName("Should return admin by ID")
    void getAdminById_Success() {
        // Given
        when(adminRepository.findById(1L)).thenReturn(Optional.of(admin));

        // Act
        AdminResponseDto result = adminService.getAdminById(1L);

        // Assert
        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(adminRepository, times(1)).findById(1L);
    }

    @Test
    @DisplayName("Should throw exception when admin not found by ID")
    void getAdminById_NotFound_ThrowsException() {
        // Given
        when(adminRepository.findById(99L)).thenReturn(Optional.empty());

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> adminService.getAdminById(99L));

        assertEquals("Admin not found!", exception.getMessage());
    }
    @Test
    @DisplayName("Should update admin successfully")
    void updateAdmin_Success() {
        // Given
        Long adminId = 1L;


        AdminRequestDto updateRequest = new AdminRequestDto();
        updateRequest.setUsername("updated_admin");
        updateRequest.setPassword("newSecurePass123");
        updateRequest.setEmail("updated@example.com");
        updateRequest.setCanManageUsers(true);


        Admin existingAdmin = new Admin();
        existingAdmin.setId(adminId);
        existingAdmin.setUsername("old_admin");

        // Mocking
        when(adminRepository.findById(adminId)).thenReturn(Optional.of(existingAdmin));

        when(adminRepository.save(any(Admin.class))).thenReturn(existingAdmin);

        // Act
        AdminResponseDto result = adminService.updateAdmin(adminId, updateRequest);

        // Assert
        assertNotNull(result);
        assertEquals("updated_admin", result.getUsername());

        verify(adminRepository).save(argThat(a -> a.getUsername().equals("updated_admin")));
        verify(adminRepository).findById(adminId);
    }

    @Test
    @DisplayName("Should delete admin successfully")
    void deleteAdmin_Success() {
        // Given
        Long id = 1L;
        doNothing().when(adminRepository).deleteById(id);

        // Act
        adminService.deleteAdmin(id);

        // Assert
        verify(adminRepository, times(1)).deleteById(id);
    }
}
