package com.reservation.event.controller;

import com.reservation.event.dto.ActivityRequest;
import com.reservation.event.dto.ActivityResponse;
import com.reservation.event.dto.TimeSlotRequest;
import com.reservation.event.dto.TimeSlotResponse;
import com.reservation.event.service.ActivityService;
import com.reservation.event.service.TimeSlotService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/hotels/{hotelId}/activities")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityService activityService;
    private final TimeSlotService timeSlotService;

    @PostMapping
    public ResponseEntity<ActivityResponse> createActivity(
            @PathVariable Long hotelId,
            @Valid @RequestBody ActivityRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(activityService.create(hotelId, request));
    }

    @GetMapping
    public ResponseEntity<List<ActivityResponse>> getAllActivities(@PathVariable Long hotelId) {
        return ResponseEntity.ok(activityService.getAllByHotel(hotelId));
    }

    @GetMapping("/{activityId}")
    public ResponseEntity<ActivityResponse> getActivityById(
            @PathVariable Long hotelId,
            @PathVariable Long activityId) {
        return ResponseEntity.ok(activityService.getById(hotelId, activityId));
    }

    @PutMapping("/{activityId}")
    public ResponseEntity<ActivityResponse> updateActivity(
            @PathVariable Long hotelId,
            @PathVariable Long activityId,
            @Valid @RequestBody ActivityRequest request) {
        return ResponseEntity.ok(activityService.update(hotelId, activityId, request));
    }

    @DeleteMapping("/{activityId}")
    public ResponseEntity<Void> deleteActivity(
            @PathVariable Long hotelId,
            @PathVariable Long activityId) {
        activityService.delete(hotelId, activityId);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{activityId}/slots")
    public ResponseEntity<TimeSlotResponse> createTimeSlot(
            @PathVariable Long hotelId,
            @PathVariable Long activityId,
            @Valid @RequestBody TimeSlotRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(timeSlotService.create(hotelId, activityId, request));
    }

    @GetMapping("/{activityId}/slots")
    public ResponseEntity<List<TimeSlotResponse>> getAvailableTimeSlots(
            @PathVariable Long hotelId,
            @PathVariable Long activityId) {
        return ResponseEntity.ok(timeSlotService.getAvailable(hotelId, activityId));
    }

    @DeleteMapping("/{activityId}/slots/{slotId}")
    public ResponseEntity<Void> deleteTimeSlot(
            @PathVariable Long hotelId,
            @PathVariable Long activityId,
            @PathVariable Long slotId) {
        timeSlotService.delete(hotelId, activityId, slotId);
        return ResponseEntity.noContent().build();
    }
}
