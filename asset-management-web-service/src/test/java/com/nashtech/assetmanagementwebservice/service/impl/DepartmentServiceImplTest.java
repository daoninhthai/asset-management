package com.nashtech.assetmanagementwebservice.service.impl;

import com.nashtech.assetmanagementwebservice.entity.Department;
import com.nashtech.assetmanagementwebservice.entity.User;
import com.nashtech.assetmanagementwebservice.exception.BadRequestException;
import com.nashtech.assetmanagementwebservice.exception.NotFoundException;
import com.nashtech.assetmanagementwebservice.model.dto.DepartmentDTO;
import com.nashtech.assetmanagementwebservice.model.request.CreateDepartmentRequest;
import com.nashtech.assetmanagementwebservice.model.request.UpdateDepartmentRequest;
import com.nashtech.assetmanagementwebservice.repository.DepartmentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DepartmentServiceImplTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DepartmentServiceImpl departmentService;

    private Department sampleDepartment;

    @BeforeEach
    public void setUp() {
        sampleDepartment = new Department();
        sampleDepartment.setId(1L);
        sampleDepartment.setCode("IT");
        sampleDepartment.setName("Information Technology");
        sampleDepartment.setDescription("IT Department");
        sampleDepartment.setCreatedDate(new Date());
        sampleDepartment.setUpdatedDate(new Date());
        sampleDepartment.setUsers(new ArrayList<>());
    }

    @Test
    @DisplayName("getAll returns list of DepartmentDTOs")
    public void getAll_ReturnsList() {
        Department second = new Department();
        second.setId(2L);
        second.setCode("HR");
        second.setName("Human Resources");
        second.setUsers(new ArrayList<>());

        when(departmentRepository.findAll()).thenReturn(Arrays.asList(sampleDepartment, second));

        List<DepartmentDTO> result = departmentService.getAll();

        assertEquals(2, result.size());
        assertEquals("IT", result.get(0).getCode());
        assertEquals("HR", result.get(1).getCode());
        verify(departmentRepository).findAll();
    }

    @Test
    @DisplayName("getById with valid id returns DepartmentDTO")
    public void getById_Found() {
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(sampleDepartment));

        DepartmentDTO result = departmentService.getById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getId());
        assertEquals("IT", result.getCode());
        assertEquals("Information Technology", result.getName());
        verify(departmentRepository).findById(1L);
    }

    @Test
    @DisplayName("getById with invalid id throws NotFoundException")
    public void getById_NotFound_ThrowsException() {
        when(departmentRepository.findById(999L)).thenReturn(Optional.empty());

        NotFoundException exception = assertThrows(NotFoundException.class,
                () -> departmentService.getById(999L));
        assertEquals("Department not found with id: 999", exception.getMessage());
        verify(departmentRepository).findById(999L);
    }

    @Test
    @DisplayName("create with valid request returns DepartmentDTO")
    public void create_Success() {
        CreateDepartmentRequest request = new CreateDepartmentRequest("FIN", "Finance", "Finance Dept");
        when(departmentRepository.existsByCode("FIN")).thenReturn(false);
        when(departmentRepository.save(any(Department.class))).thenAnswer(invocation -> {
            Department dept = invocation.getArgument(0);
            dept.setId(3L);
            return dept;
        });

        DepartmentDTO result = departmentService.create(request);

        assertNotNull(result);
        assertEquals("FIN", result.getCode());
        assertEquals("Finance", result.getName());
        verify(departmentRepository).existsByCode("FIN");
        verify(departmentRepository).save(any(Department.class));
    }

    @Test
    @DisplayName("create with duplicate code throws BadRequestException")
    public void create_DuplicateCode_ThrowsException() {
        CreateDepartmentRequest request = new CreateDepartmentRequest("IT", "IT Duplicate", "Desc");
        when(departmentRepository.existsByCode("IT")).thenReturn(true);

        BadRequestException exception = assertThrows(BadRequestException.class,
                () -> departmentService.create(request));
        assertEquals("Department with code IT already exists", exception.getMessage());
        verify(departmentRepository).existsByCode("IT");
        verify(departmentRepository, never()).save(any(Department.class));
    }

    @Test
    @DisplayName("update with valid id returns updated DepartmentDTO")
    public void update_Success() {
        UpdateDepartmentRequest request = new UpdateDepartmentRequest("Updated IT", "Updated description");
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(sampleDepartment));
        when(departmentRepository.save(any(Department.class))).thenReturn(sampleDepartment);

        DepartmentDTO result = departmentService.update(1L, request);

        assertNotNull(result);
        assertEquals("Updated IT", result.getName());
        verify(departmentRepository).findById(1L);
        verify(departmentRepository).save(any(Department.class));
    }

    @Test
    @DisplayName("update with invalid id throws NotFoundException")
    public void update_NotFound_ThrowsException() {
        UpdateDepartmentRequest request = new UpdateDepartmentRequest("Name", "Desc");
        when(departmentRepository.findById(999L)).thenReturn(Optional.empty());

        assertThrows(NotFoundException.class, () -> departmentService.update(999L, request));
        verify(departmentRepository).findById(999L);
        verify(departmentRepository, never()).save(any(Department.class));
    }

    @Test
    @DisplayName("delete with valid id and no users succeeds")
    public void delete_Success() {
        when(departmentRepository.findById(1L)).thenReturn(Optional.of(sampleDepartment));
        doNothing().when(departmentRepository).delete(sampleDepartment);

        assertDoesNotThrow(() -> departmentService.delete(1L));
        verify(departmentRepository).findById(1L);
        verify(departmentRepository).delete(sampleDepartment);
    }

    @Test
    @DisplayName("delete with users assigned throws BadRequestException")
    public void delete_WithUsers_ThrowsException() {
        User user = new User();
        user.setId(1);
        user.setUsername("testuser");
        sampleDepartment.setUsers(Collections.singletonList(user));

        when(departmentRepository.findById(1L)).thenReturn(Optional.of(sampleDepartment));

        BadRequestException exception = assertThrows(BadRequestException.class,
                () -> departmentService.delete(1L));
        assertEquals("Cannot delete department that has users assigned to it", exception.getMessage());
        verify(departmentRepository).findById(1L);
        verify(departmentRepository, never()).delete(any(Department.class));
    }
}
