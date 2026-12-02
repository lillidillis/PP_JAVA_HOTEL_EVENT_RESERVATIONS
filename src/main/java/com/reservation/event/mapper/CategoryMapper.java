package com.reservation.event.mapper;

import com.reservation.event.dto.CategoryRequest;
import com.reservation.event.dto.CategoryResponse;
import com.reservation.event.entity.Category;
import org.springframework.stereotype.Component;

@Component
public class CategoryMapper {

    public Category toEntity(CategoryRequest request) {
        Category category = new Category();
        category.setName(request.name());
        return category;
    }

    public CategoryResponse toResponse(Category category) {
        return new CategoryResponse(
                category.getId(),
                category.getName()
        );
    }
}
