package org.example.software_lab_8.Dto;

import lombok.Data;
import java.util.List;

@Data
public class BookDto {
    private Long id;
    private String title;
    private String author;
    private String libraryName;
    private List<String> studentNames;
}