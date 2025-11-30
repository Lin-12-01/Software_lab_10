package org.example.software_lab_8.Mapper;

import org.example.software_lab_8.Entity.Library;
import org.example.software_lab_8.Dto.LibraryDto;
import org.mapstruct.*;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface LibraryMapper {
    LibraryDto toDto(Library library);
    Library toEntity(LibraryDto dto);
    void updateLibraryFromDto(LibraryDto dto, @MappingTarget Library library);
}