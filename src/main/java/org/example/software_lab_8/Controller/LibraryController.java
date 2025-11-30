package org.example.software_lab_8.Controller;

import lombok.RequiredArgsConstructor;
import org.example.software_lab_8.Dto.LibraryDto;
import org.example.software_lab_8.Service.LibraryService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/libraries")
@RequiredArgsConstructor
public class LibraryController {
    private final LibraryService service;

    @PostMapping
    public LibraryDto create(@RequestBody LibraryDto dto) {
        return service.createLibrary(dto);
    }

    @GetMapping
    public List<LibraryDto> getAll() {
        return service.getAllLibraries();
    }

    @GetMapping("/{id}")
    public LibraryDto getOne(@PathVariable Long id) {
        return service.getLibrary(id);
    }

    @PutMapping("/{id}")
    public LibraryDto update(@PathVariable Long id, @RequestBody LibraryDto dto) {
        return service.updateLibrary(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteLibrary(id);
    }
}