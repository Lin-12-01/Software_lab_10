package org.example.software_lab_8.Dto;

import lombok.Data;
import java.util.List;

@Data
public class LibraryDto {
    private Long id;
    private String name;
    private String address;
    private List<BookSimpleDto> books;
}