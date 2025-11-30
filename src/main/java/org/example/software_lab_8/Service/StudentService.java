package org.example.software_lab_8.Service;

import lombok.RequiredArgsConstructor;
import org.example.software_lab_8.Dto.StudentDto;
import org.example.software_lab_8.Entity.Student;
import org.example.software_lab_8.Mapper.StudentMapper;
import org.example.software_lab_8.Repository.BookRepository;
import org.example.software_lab_8.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.example.software_lab_8.Entity.Book;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    private final BookRepository bookRepository;
    @Qualifier("studentMapperImpl")
    private final StudentMapper mapper;

    public StudentDto createStudent(StudentDto dto) {
        Student student = mapper.toEntity(dto);
        return mapper.toDto(studentRepository.save(student));
    }

    public StudentDto borrowBook(Long studentId, Long bookId) {
        Student student = studentRepository.findById(studentId).orElse(null);
        Book book = bookRepository.findById(bookId).orElse(null);

        if (student != null && book != null) {
            student.getBorrowedBooks().add(book);
            studentRepository.save(student);
        }
        return mapper.toDto(student);
    }

    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentDto> dtos = new ArrayList<>();
        for (Student student : students) {
            StudentDto dto = mapper.toDto(student);
            dtos.add(dto);
        }
        return dtos;
    }

    public StudentDto getStudent(Long id) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student != null) {
            return mapper.toDto(student);
        } else {
            return null;
        }
    }

    public StudentDto updateStudent(Long id, StudentDto dto) {
        Student student = studentRepository.findById(id).orElse(null);
        if (student != null) {
            mapper.updateStudentFromDto(dto, student);
            Student savedStudent = studentRepository.save(student);
            return mapper.toDto(savedStudent);
        } else {
            return null;
        }
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }
}