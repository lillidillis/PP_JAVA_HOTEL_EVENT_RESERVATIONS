package com.reservation.event.service;

import com.reservation.event.dto.HotelRequest;
import com.reservation.event.dto.HotelResponse;
import com.reservation.event.entity.Hotel;
import com.reservation.event.exception.DuplicateResourceException;
import com.reservation.event.exception.ResourceNotFoundException;
import com.reservation.event.mapper.HotelMapper;
import com.reservation.event.repository.HotelRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class HotelService {

    private final HotelRepository hotelRepository;
    private final HotelMapper hotelMapper;

    @Transactional
    public HotelResponse create(HotelRequest request) {
        if (hotelRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Hotel with email '" + request.email() + "' already exists");
        }
        Hotel hotel = hotelMapper.toEntity(request);
        Hotel saved = hotelRepository.save(hotel);
        return hotelMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<HotelResponse> getAll() {
        return hotelRepository.findAll().stream()
                .map(hotelMapper::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public HotelResponse getById(Long id) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + id));
        return hotelMapper.toResponse(hotel);
    }

    @Transactional
    public HotelResponse update(Long id, HotelRequest request) {
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Hotel not found with id: " + id));

        if (!hotel.getEmail().equals(request.email()) && hotelRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("Hotel with email '" + request.email() + "' already exists");
        }

        hotel.setName(request.name());
        hotel.setCity(request.city());
        hotel.setEmail(request.email());

        Hotel updated = hotelRepository.save(hotel);
        return hotelMapper.toResponse(updated);
    }

    @Transactional
    public void delete(Long id) {
        if (!hotelRepository.existsById(id)) {
            throw new ResourceNotFoundException("Hotel not found with id: " + id);
        }
        hotelRepository.deleteById(id);
    }
}