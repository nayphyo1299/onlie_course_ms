package com.np.OnlineCourseMS.Dto;

import com.np.OnlineCourseMS.entities.Category;

public record CategoryResponse(
        Long id,
        String categoryName
) {

    public static CategoryResponse fromEntity(Category category){
        return new CategoryResponse(category.getId(),category.getCategoryName());
    }
}
