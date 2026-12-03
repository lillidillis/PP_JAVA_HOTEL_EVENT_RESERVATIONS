package com.reservation.event.mapper;

import com.reservation.event.dto.ActivityRequest;
import com.reservation.event.dto.ActivityResponse;
import com.reservation.event.dto.CategoryResponse;
import com.reservation.event.entity.Activity;
import com.reservation.event.entity.Category;
import com.reservation.event.entity.Hotel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class ActivityMapper {

    private final CategoryMapper categoryMapper;

    public Activity toEntity(ActivityRequest request, Hotel hotel, Set<Category> categories) {
        Activity activity = new Activity();
        activity.setTitle(request.title());
        activity.setDescription(request.description());
        activity.setPricePerPerson(request.pricePerPerson());
        activity.setDurationMinutes(request.durationMinutes());
        activity.setMaxCapacity(request.maxCapacity());
        activity.setHotel(hotel);
        activity.setCategories(categories);
        return activity;
    }

    public ActivityResponse toResponse(Activity activity) {
        List<CategoryResponse> categoryResponses = activity.getCategories().stream()
                .map(categoryMapper::toResponse)
                .toList();

        return new ActivityResponse(
                activity.getId(),
                activity.getTitle(),
                activity.getDescription(),
                activity.getPricePerPerson(),
                activity.getDurationMinutes(),
                activity.getMaxCapacity(),
                activity.getHotel().getId(),
                categoryResponses
        );
    }
}
