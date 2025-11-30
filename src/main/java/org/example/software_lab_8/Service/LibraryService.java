package org.example.software_lab_8.Service;

import lombok.RequiredArgsConstructor;

import org.example.software_lab_8.Dto.LibraryDto;
import org.example.software_lab_8.Mapper.LibraryMapper;
import org.example.software_lab_8.Repository.LibraryRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.example.software_lab_8.Entity.Library;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LibraryService {
    private final LibraryRepository libraryRepository;
    @Qualifier("libraryMapperImpl")
    private final LibraryMapper mapper;

    public LibraryDto createLibrary(LibraryDto dto) {
        Library library = mapper.toEntity(dto);
        return mapper.toDto(libraryRepository.save(library));
    }

    public List<LibraryDto> getAllLibraries() {
        List<Library> libraries = libraryRepository.findAll();
        List<LibraryDto> dtos = new ArrayList<>();
        for (Library library : libraries) {
            LibraryDto dto = mapper.toDto(library);
            dtos.add(dto);
        }
        return dtos;
    }

    public LibraryDto getLibrary(Long id) {
        Library library = libraryRepository.findById(id).orElse(null);
        if (library != null) {
            return mapper.toDto(library);
        } else {
            return null;
        }
    }

    public LibraryDto updateLibrary(Long id, LibraryDto dto) {
        Library library = libraryRepository.findById(id).orElse(null);
        if (library != null) {
            mapper.updateLibraryFromDto(dto, library);
            Library savedLibrary = libraryRepository.save(library);
            return mapper.toDto(savedLibrary);
        } else {
            return null;
        }
    }
    public void deleteLibrary(Long id) {
        libraryRepository.deleteById(id);
    }
}