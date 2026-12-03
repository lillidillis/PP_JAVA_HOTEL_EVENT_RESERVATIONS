package com.reservation.event.service;

import com.reservation.event.dto.TimeSlotRequest;
import com.reservation.event.dto.TimeSlotResponse;
import com.reservation.event.entity.Activity;
import com.reservation.event.entity.TimeSlot;
import com.reservation.event.exception.BusinessRuleException;
import com.reservation.event.exception.ResourceNotFoundException;
import com.reservation.event.mapper.TimeSlotMapper;
import com.reservation.event.repository.ActivityRepository;
import com.reservation.event.repository.TimeSlotRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TimeSlotService {

    private final TimeSlotRepository timeSlotRepository;
    private final ActivityRepository activityRepository;
    private final TimeSlotMapper timeSlotMapper;

    @Transactional
    public TimeSlotResponse create(Long hotelId, Long activityId, TimeSlotRequest request) {
        Activity activity = activityRepository.findByIdAndHotelId(activityId, hotelId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Activity not found with id: " + activityId + " for hotel id: " + hotelId));

        LocalDateTime endTime = request.endTime() != null
                ? request.endTime()
                : request.startTime().plusMinutes(activity.getDurationMinutes());

        if (!endTime.isAfter(request.startTime())) {
            throw new BusinessRuleException("End time must be after start time");
        }

        TimeSlot timeSlot = timeSlotMapper.toEntity(request, activity, endTime);
        TimeSlot saved = timeSlotRepository.save(timeSlot);
        return timeSlotMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<TimeSlotResponse> getAvailable(Long hotelId, Long activityId) {
        if (activityRepository.findByIdAndHotelId(activityId, hotelId).isEmpty()) {
            throw new ResourceNotFoundException(
                    "Activity not found with id: " + activityId + " for hotel id: " + hotelId);
        }
        return timeSlotRepository.findAvailable(activityId, LocalDateTime.now()).stream()
                .map(timeSlotMapper::toResponse)
                .toList();
    }

    @Transactional
    public void delete(Long hotelId, Long activityId, Long slotId) {
        if (activityRepository.findByIdAndHotelId(activityId, hotelId).isEmpty()) {
            throw new ResourceNotFoundException(
                    "Activity not found with id: " + activityId + " for hotel id: " + hotelId);
        }

        TimeSlot timeSlot = timeSlotRepository.findById(slotId)
                .orElseThrow(() -> new ResourceNotFoundException("TimeSlot not found with id: " + slotId));

        if (!timeSlot.getActivity().getId().equals(activityId)) {
            throw new ResourceNotFoundException(
                    "TimeSlot not found with id: " + slotId + " for activity id: " + activityId);
        }

        timeSlotRepository.delete(timeSlot);
    }
}
