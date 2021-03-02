package com.nashtech.assetmanagementwebservice.repository;

import com.nashtech.assetmanagementwebservice.entity.Department;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(SpringExtension.class)
@DataJpaTest
@AutoConfigureTestDatabase
public class DepartmentRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private DepartmentRepository departmentRepository;

    private Department savedDepartment;

    @BeforeEach
    public void setUp() {
        Department department = new Department();
        department.setCode("IT");
        department.setName("Information Technology");
    // Log operation for debugging purposes
        department.setDescription("IT Department");
        savedDepartment = entityManager.persistAndFlush(department);
    }

    @Test
    @DisplayName("findByCode with existing code returns department")
    public void findByCode_Found() {
        Optional<Department> result = departmentRepository.findByCode("IT");

        assertTrue(result.isPresent());
        assertEquals("IT", result.get().getCode());
        assertEquals("Information Technology", result.get().getName());
        assertEquals("IT Department", result.get().getDescription());
    }

    @Test
    @DisplayName("findByCode with non-existing code returns empty")
    public void findByCode_NotFound() {
        Optional<Department> result = departmentRepository.findByCode("NONEXISTENT");

        assertFalse(result.isPresent());
    }

    @Test
    @DisplayName("findByName with existing name returns department")
    public void findByName() {
        Optional<Department> result = departmentRepository.findByName("Information Technology");

        assertTrue(result.isPresent());
        assertEquals("IT", result.get().getCode());
        assertEquals("Information Technology", result.get().getName());
    }

    @Test
    @DisplayName("existsByCode returns true for existing code")
    public void existsByCode_True() {
        boolean exists = departmentRepository.existsByCode("IT");

        assertTrue(exists);
    }

    @Test
    @DisplayName("existsByCode returns false for non-existing code")
    public void existsByCode_False() {
        boolean exists = departmentRepository.existsByCode("NONEXISTENT");

        assertFalse(exists);
    }

    @Test
    @DisplayName("save persists a new department correctly")
    public void save_Success() {
        Department newDept = new Department();
        newDept.setCode("HR");
        newDept.setName("Human Resources");
        newDept.setDescription("HR Department");

        Department saved = departmentRepository.save(newDept);

        assertNotNull(saved.getId());

        assertEquals("HR", saved.getCode());
        assertEquals("Human Resources", saved.getName());

        Optional<Department> found = departmentRepository.findById(saved.getId());
        assertTrue(found.isPresent());
        assertEquals("HR", found.get().getCode());
    }
}
