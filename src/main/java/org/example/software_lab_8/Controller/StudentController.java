package org.example.software_lab_8.Controller;

import lombok.RequiredArgsConstructor;
import org.example.software_lab_8.Dto.StudentDto;
import org.example.software_lab_8.Service.StudentService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService service;

    @PostMapping
    public StudentDto create(@RequestBody StudentDto dto) {
        return service.createStudent(dto);
    }

    @PostMapping("/{studentId}/borrow/{bookId}")
    public StudentDto borrowBook(@PathVariable Long studentId, @PathVariable Long bookId) {
        return service.borrowBook(studentId, bookId);
    }

    @GetMapping
    public List<StudentDto> getAll() {
        return service.getAllStudents();
    }

    @GetMapping("/{id}")
    public StudentDto getOne(@PathVariable Long id) {
        return service.getStudent(id);
    }

    @PutMapping("/{id}")
    public StudentDto update(@PathVariable Long id, @RequestBody StudentDto dto) {
        return service.updateStudent(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteStudent(id);
    }
}