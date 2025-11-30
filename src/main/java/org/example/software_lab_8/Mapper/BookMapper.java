package org.example.software_lab_8.Mapper;

import org.example.software_lab_8.Dto.BookDto;
import org.example.software_lab_8.Entity.Student;
import org.example.software_lab_8.Entity.Book;
import org.mapstruct.*;
import java.util.ArrayList;
import java.util.List;

@Mapper(componentModel = "spring")
public interface BookMapper {
    @Mapping(source = "library.name", target = "libraryName")
    BookDto toDto(Book book);
    @Mapping(target = "library", ignore = true)
    @Mapping(target = "students", ignore = true)
    Book toEntity(BookDto dto);

    void updateBookFromDto(BookDto dto, @MappingTarget Book book);

    default List<String> mapStudents(List<Student> students) {
        List<String> names = new ArrayList<>();
        if (students != null) {
            for (Student student : students) {
                names.add(student.getName());
            }
        }
        return names;
    }
}