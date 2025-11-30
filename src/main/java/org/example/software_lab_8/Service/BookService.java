package org.example.software_lab_8.Service;

import lombok.RequiredArgsConstructor;
import org.example.software_lab_8.Dto.BookDto;
import org.example.software_lab_8.Entity.Book;
import org.example.software_lab_8.Entity.Library;
import org.example.software_lab_8.Mapper.BookMapper;
import org.example.software_lab_8.Repository.BookRepository;
import org.example.software_lab_8.Repository.LibraryRepository;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookService {
    private final BookRepository bookRepository;
    private final LibraryRepository libraryRepository;
    @Qualifier("bookMapperImpl")
    private final BookMapper mapper;

    public BookDto createBook(Long libraryId, BookDto dto) {
        Library library = libraryRepository.findById(libraryId).orElse(null);
        Book book = mapper.toEntity(dto);
        book.setLibrary(library);
        return mapper.toDto(bookRepository.save(book));
    }

    public List<BookDto> getAllBooks() {
        List<Book> entities = bookRepository.findAll();
        List<BookDto> dtos = new ArrayList<>();
        for (Book book : entities) {
            BookDto dto = mapper.toDto(book);
            dtos.add(dto);
        }
        return dtos;
    }

    public BookDto getBook(Long id) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book != null) {
            return mapper.toDto(book);
        } else {
            return null;
        }
    }

    public BookDto updateBook(Long id, BookDto dto) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book != null) {
            mapper.updateBookFromDto(dto, book);
            Book savedBook = bookRepository.save(book);
            return mapper.toDto(savedBook);
        } else {
            return null;
        }
    }

    public void deleteBook(Long id) {
        bookRepository.deleteById(id);
    }
}