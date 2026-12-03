package com.reservation.event.mapper;

import com.reservation.event.dto.TimeSlotRequest;
import com.reservation.event.dto.TimeSlotResponse;
import com.reservation.event.entity.Activity;
import com.reservation.event.entity.TimeSlot;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class TimeSlotMapper {

    public TimeSlot toEntity(TimeSlotRequest request, Activity activity, LocalDateTime endTime) {
        TimeSlot timeSlot = new TimeSlot();
        timeSlot.setStartTime(request.startTime());
        timeSlot.setEndTime(endTime);
        timeSlot.setAvailableSpots(activity.getMaxCapacity());
        timeSlot.setActivity(activity);
        return timeSlot;
    }

    public TimeSlotResponse toResponse(TimeSlot timeSlot) {
        return new TimeSlotResponse(
                timeSlot.getId(),
                timeSlot.getStartTime(),
                timeSlot.getEndTime(),
                timeSlot.getAvailableSpots(),
                timeSlot.getActivity().getId()
        );
    }
}