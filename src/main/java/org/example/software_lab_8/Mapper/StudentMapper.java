package org.example.software_lab_8.Mapper;

import org.example.software_lab_8.Dto.StudentDto;
import org.example.software_lab_8.Entity.Student;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface StudentMapper {
    StudentDto toDto(Student student);
    @Mapping(target = "borrowedBooks", ignore = true)
    Student toEntity(StudentDto dto);

    void updateStudentFromDto(StudentDto dto, @MappingTarget Student student);
}