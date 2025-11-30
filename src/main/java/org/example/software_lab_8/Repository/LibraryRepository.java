package org.example.software_lab_8.Repository;

import org.example.software_lab_8.Entity.Library;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibraryRepository extends JpaRepository<Library, Long> {}