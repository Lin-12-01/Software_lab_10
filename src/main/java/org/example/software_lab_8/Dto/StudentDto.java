package org.example.software_lab_8.Dto;

import lombok.Data;
import java.util.List;

@Data
public class StudentDto {
    private Long id;
    private String name;
    private String email;
    private List<BookSimpleDto> borrowedBooks;
}