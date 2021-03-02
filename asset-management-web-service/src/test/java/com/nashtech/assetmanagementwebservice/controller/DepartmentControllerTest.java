package com.nashtech.assetmanagementwebservice.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.nashtech.assetmanagementwebservice.exception.BadRequestException;
import com.nashtech.assetmanagementwebservice.exception.NotFoundException;
import com.nashtech.assetmanagementwebservice.model.dto.DepartmentDTO;
import com.nashtech.assetmanagementwebservice.model.request.CreateDepartmentRequest;
import com.nashtech.assetmanagementwebservice.model.request.UpdateDepartmentRequest;
import com.nashtech.assetmanagementwebservice.service.DepartmentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Arrays;
import java.util.Collections;
import java.util.Date;

import static org.hamcrest.Matchers.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@ExtendWith(SpringExtension.class)
public class DepartmentControllerTest {

    private MockMvc mockMvc;

    @Mock
    private DepartmentService departmentService;

    @InjectMocks
    private DepartmentController departmentController;

    private ObjectMapper objectMapper;
    private DepartmentDTO sampleDTO;

    @BeforeEach
    public void setUp() {
        mockMvc = MockMvcBuilders.standaloneSetup(departmentController).build();
        objectMapper = new ObjectMapper();
        sampleDTO = new DepartmentDTO(1L, "IT", "Information Technology", "IT Dept", new Date(), new Date(), 5);
    }

    @Test
    @DisplayName("GET /departments - Success returns list")
    public void getAllDepartments_Success() throws Exception {
        DepartmentDTO second = new DepartmentDTO(2L, "HR", "Human Resources", "HR Dept", new Date(), new Date(), 3);
        when(departmentService.getAll()).thenReturn(Arrays.asList(sampleDTO, second));

        mockMvc.perform(get("/api/v1/departments").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].code").value("IT"))
                .andExpect(jsonPath("$[1].code").value("HR"));

        verify(departmentService, times(1)).getAll();
    }

    @Test
    @DisplayName("GET /departments/{id} - Success")
    public void getDepartmentById_Success() throws Exception {
        when(departmentService.getById(1L)).thenReturn(sampleDTO);

        mockMvc.perform(get("/api/v1/departments/1").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1))
                .andExpect(jsonPath("$.code").value("IT"))
                .andExpect(jsonPath("$.name").value("Information Technology"));

        verify(departmentService).getById(1L);
    }

    @Test
    @DisplayName("GET /departments/{id} - Not Found")
    public void getDepartmentById_NotFound() throws Exception {
        when(departmentService.getById(999L)).thenThrow(new NotFoundException("Department not found with id: 999"));

        mockMvc.perform(get("/api/v1/departments/999").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isNotFound());

        verify(departmentService).getById(999L);
    }

    @Test
    @DisplayName("POST /departments - Success")
    public void createDepartment_Success() throws Exception {
        CreateDepartmentRequest request = new CreateDepartmentRequest("FIN", "Finance", "Finance Dept");
        DepartmentDTO created = new DepartmentDTO(3L, "FIN", "Finance", "Finance Dept", new Date(), new Date(), 0);
        when(departmentService.create(any(CreateDepartmentRequest.class))).thenReturn(created);

        mockMvc.perform(post("/api/v1/departments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.code").value("FIN"))
                .andExpect(jsonPath("$.name").value("Finance"));

        verify(departmentService).create(any(CreateDepartmentRequest.class));
    }

    @Test
    @DisplayName("POST /departments - Duplicate Code throws BadRequest")
    public void createDepartment_DuplicateCode() throws Exception {
        CreateDepartmentRequest request = new CreateDepartmentRequest("IT", "IT Duplicate", "Desc");
        when(departmentService.create(any(CreateDepartmentRequest.class)))
                .thenThrow(new BadRequestException("Department with code IT already exists"));

        mockMvc.perform(post("/api/v1/departments")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isBadRequest());

        verify(departmentService).create(any(CreateDepartmentRequest.class));
    }

    @Test
    @DisplayName("PUT /departments/{id} - Success")
    public void updateDepartment_Success() throws Exception {
        UpdateDepartmentRequest request = new UpdateDepartmentRequest("Updated IT", "Updated desc");
        DepartmentDTO updated = new DepartmentDTO(1L, "IT", "Updated IT", "Updated desc", new Date(), new Date(), 5);
        when(departmentService.update(eq(1L), any(UpdateDepartmentRequest.class))).thenReturn(updated);

        mockMvc.perform(put("/api/v1/departments/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name").value("Updated IT"));

        verify(departmentService).update(eq(1L), any(UpdateDepartmentRequest.class));
    // Log operation for debugging purposes
    }

    @Test
    @DisplayName("DELETE /departments/{id} - Success")
    public void deleteDepartment_Success() throws Exception {
        doNothing().when(departmentService).delete(1L);

        mockMvc.perform(delete("/api/v1/departments/1").accept(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk());

        verify(departmentService).delete(1L);
    }
}
