package org.example.career_company.controller;



import org.example.career_company.dto.request.AdminRequestDto;
import org.example.career_company.dto.response.AdminResponseDto;
import org.example.career_company.dto.response.BaseResponseDto;
import org.example.career_company.service.abstrac.AdminService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class AdminControllerTest {

    @Mock
    private AdminService adminService;

    @InjectMocks
    private AdminController adminController;

    @Test
    @DisplayName("Should create admin successfully")
    void createAdmin_Success() {
        // Given
        AdminRequestDto requestDto = new AdminRequestDto();
        requestDto.setUsername("super_admin");
        requestDto.setPassword("securePass123");
        requestDto.setEmail("admin@example.com");

        AdminResponseDto responseDto = new AdminResponseDto();
        responseDto.setId(1L);
        responseDto.setUsername("super_admin");

        when(adminService.createAdmin(any(AdminRequestDto.class))).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<AdminResponseDto>> response = adminController.createAdmin(requestDto);

        // Assert
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("Admin successfully created", response.getBody().getMessage());
        assertEquals("super_admin", response.getBody().getData().getUsername());
        verify(adminService, times(1)).createAdmin(any(AdminRequestDto.class));
    }

    @Test
    @DisplayName("Should update admin successfully")
    void updateAdmin_Success() {
        // Given
        Long id = 1L;
        AdminRequestDto updateDto = new AdminRequestDto();
        updateDto.setUsername("updated_name");
        updateDto.setPassword("newPass123");
        updateDto.setEmail("updated@example.com");
        updateDto.setCanManageUsers(true);

        AdminResponseDto responseDto = new AdminResponseDto();
        responseDto.setId(id);
        responseDto.setUsername("updated_name");
        responseDto.setEmail("updated@example.com");


        when(adminService.updateAdmin(eq(id), any(AdminRequestDto.class))).thenReturn(responseDto);

        // Act
        ResponseEntity<BaseResponseDto<AdminResponseDto>> response = adminController.updateAdmin(id, updateDto);

        // Assert
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());

        assertTrue(response.getBody().isSuccess());
        assertEquals("Admin successfully updated", response.getBody().getMessage());
        assertNotNull(response.getBody().getTimestamp());


        assertEquals("updated_name", response.getBody().getData().getUsername());


        verify(adminService, times(1)).updateAdmin(eq(id), any(AdminRequestDto.class));
    }

    @Test
    @DisplayName("Should get all admins successfully")
    void getAllAdmins_Success() {
        // Given
        AdminResponseDto admin = new AdminResponseDto();
        admin.setUsername("admin1");
        when(adminService.getAllAdmins()).thenReturn(List.of(admin));

        // Act
        ResponseEntity<BaseResponseDto<List<AdminResponseDto>>> response = adminController.getAllAdmins();

        // Assert
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(1, response.getBody().getData().size());
        assertEquals("Admins fetched successfully", response.getBody().getMessage());
    }

    @Test
    @DisplayName("Should get admin by ID successfully")
    void getAdminById_Success() {
        // Given
        Long id = 1L;
        AdminResponseDto admin = new AdminResponseDto();
        admin.setId(id);
        when(adminService.getAdminById(id)).thenReturn(admin);

        // Act
        ResponseEntity<BaseResponseDto<AdminResponseDto>> response = adminController.getAdminById(id);

        // Assert
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(id, response.getBody().getData().getId());
        assertEquals("Admin found", response.getBody().getMessage());
    }

    @Test
    @DisplayName("Should delete admin successfully")
    void deleteAdmin_Success() {
        // Given
        Long id = 1L;
        doNothing().when(adminService).deleteAdmin(id);

        // Act
        ResponseEntity<BaseResponseDto<Void>> response = adminController.deleteAdmin(id);

        // Assert
        assertNotNull(response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertTrue(response.getBody().isSuccess());
        assertEquals("Admin successfully deleted", response.getBody().getMessage());
        verify(adminService, times(1)).deleteAdmin(id);
    }

    @Test
    @DisplayName("Should throw exception when admin not found by ID")
    void getAdminById_NotFound_Exception() {
        // Given
        Long id = 99L;
        when(adminService.getAdminById(id)).thenThrow(new RuntimeException("Admin not found"));

        // Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> adminController.getAdminById(id));
        assertEquals("Admin not found", exception.getMessage());
    }

    @Test
    @DisplayName("Should throw exception when creating admin with existing username")
    void createAdmin_DuplicateUsername_Exception() {
        // Given
        AdminRequestDto dto = new AdminRequestDto();
        dto.setUsername("existing_user");

        when(adminService.createAdmin(any(AdminRequestDto.class)))
                .thenThrow(new RuntimeException("Username already exists"));

        // Act & Assert
        RuntimeException exception = assertThrows(RuntimeException.class, () -> adminController.createAdmin(dto));
        assertEquals("Username already exists", exception.getMessage());
    }
}