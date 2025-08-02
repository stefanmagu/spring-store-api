package com.api.store.mappers;

import com.api.store.dtos.ProductDto;
import com.api.store.entities.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

@Mapper(componentModel = "spring")
public interface ProductMapper {
    @Mapping(target = "categoryId", source = "category.id")
    ProductDto toDto(Product product);

    Product toEntity(ProductDto dto);

    @Mapping(target = "id", ignore = true)
    void updateEntity(ProductDto dto, @MappingTarget Product product);
}
