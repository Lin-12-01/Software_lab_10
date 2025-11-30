package org.example.software_lab_8.Repository;

import org.example.software_lab_8.Entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {}