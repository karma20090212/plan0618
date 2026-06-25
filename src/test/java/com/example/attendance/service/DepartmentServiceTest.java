package com.example.attendance.service;

import com.example.attendance.entity.Department;
import com.example.attendance.repository.DepartmentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DepartmentServiceTest {

    @Mock
    private DepartmentRepository departmentRepository;

    @InjectMocks
    private DepartmentService departmentService;

    @Test
    void getAll_shouldReturnAllDepartments() {
        Department d1 = new Department();
        d1.setId(1L);
        d1.setName("Development");

        Department d2 = new Department();
        d2.setId(2L);
        d2.setName("Sales");

        when(departmentRepository.findAll()).thenReturn(Arrays.asList(d1, d2));

        List<Department> result = departmentService.getAll();

        assertEquals(2, result.size());
        verify(departmentRepository, times(1)).findAll();
    }

    @Test
    void getById_shouldReturnDepartment_whenExists() {
        Department dept = new Department();
        dept.setId(1L);
        dept.setName("Development");

        when(departmentRepository.findById(1L)).thenReturn(Optional.of(dept));

        Department result = departmentService.getById(1L);

        assertEquals("Development", result.getName());
    }

    @Test
    void getById_shouldThrowException_whenNotExists() {
        when(departmentRepository.findById(99L)).thenReturn(Optional.empty());

        RuntimeException ex = assertThrows(RuntimeException.class,
                () -> departmentService.getById(99L));

        assertTrue(ex.getMessage().contains("99"));
    }

    @Test
    void create_shouldSaveAndReturnDepartment() {
        Department dept = new Department();
        dept.setName("New Dept");

        when(departmentRepository.save(dept)).thenReturn(dept);

        Department result = departmentService.create(dept);

        assertEquals("New Dept", result.getName());
        verify(departmentRepository, times(1)).save(dept);
    }
}