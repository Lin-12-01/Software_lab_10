package org.example.software_lab_8.Controller;

import lombok.RequiredArgsConstructor;
import org.example.software_lab_8.Dto.BookDto;
import org.example.software_lab_8.Service.BookService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {
    private final BookService service;

    @PostMapping
    public BookDto create(@RequestParam Long libraryId, @RequestBody BookDto dto) {
        return service.createBook(libraryId, dto);
    }

    @GetMapping
    public List<BookDto> getAll() {
        return service.getAllBooks();
    }

    @GetMapping("/{id}")
    public BookDto getOne(@PathVariable Long id) {
        return service.getBook(id);
    }

    @PutMapping("/{id}")
    public BookDto update(@PathVariable Long id, @RequestBody BookDto dto) {
        return service.updateBook(id, dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteBook(id);
    }
}