package com.reservation.event.service;

import com.reservation.event.dto.ActivityRequest;
import com.reservation.event.dto.ActivityResponse;
import com.reservation.event.entity.Activity;
import com.reservation.event.entity.Category;
import com.reservation.event.entity.Hotel;
import com.reservation.event.exception.ResourceNotFoundException;
import com.reservation.event.mapper.ActivityMapper;
import com.reservation.event.repository.ActivityRepository;
import com.reservation.event.repository.CategoryRepository;
import com.reservation.event.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final HotelRepository hotelRepository;
    private final CategoryRepository categoryRepository;
    private final ActivityMapper activityMapper;

    @Transactional
    public ActivityResponse create(Long hotelId, ActivityRequest request) {
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + hotelId));

        Set<Category> categories = resolveCategories(request.categoryIds());
        Activity activity = activityMapper.toEntity(request, hotel, categories);
        Activity saved = activityRepository.save(activity);
        return activityMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<ActivityResponse> getAllByHotel(Long hotelId) {
        if (!hotelRepository.existsById(hotelId)) {
            throw new ResourceNotFoundException("Hotel not found with id: " + hotelId);
        }
        return activityRepository.findAllByHotelId(hotelId).stream()
                .map(activityMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public ActivityResponse getById(Long hotelId, Long activityId) {
        Activity activity = activityRepository.findByIdAndHotelId(activityId, hotelId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Activity not found with id: " + activityId + " for hotel id: " + hotelId));
        return activityMapper.toResponse(activity);
    }

    @Transactional
    public ActivityResponse update(Long hotelId, Long activityId, ActivityRequest request) {
        Activity activity = activityRepository.findByIdAndHotelId(activityId, hotelId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Activity not found with id: " + activityId + " for hotel id: " + hotelId));

        Set<Category> categories = resolveCategories(request.categoryIds());

        activity.setTitle(request.title());
        activity.setDescription(request.description());
        activity.setPricePerPerson(request.pricePerPerson());
        activity.setDurationMinutes(request.durationMinutes());
        activity.setMaxCapacity(request.maxCapacity());
        activity.setCategories(categories);

        Activity updated = activityRepository.save(activity);
        return activityMapper.toResponse(updated);
    }

    @Transactional
    public void delete(Long hotelId, Long activityId) {
        Activity activity = activityRepository.findByIdAndHotelId(activityId, hotelId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Activity not found with id: " + activityId + " for hotel id: " + hotelId));
        activityRepository.delete(activity);
    }

    private Set<Category> resolveCategories(Set<Long> categoryIds) {
        if (categoryIds == null || categoryIds.isEmpty()) {
            return new HashSet<>();
        }
        List<Category> found = categoryRepository.findAllById(categoryIds);
        if (found.size() != categoryIds.size()) {
            throw new ResourceNotFoundException("One or more categories not found");
        }
        return new HashSet<>(found);
    }
}
