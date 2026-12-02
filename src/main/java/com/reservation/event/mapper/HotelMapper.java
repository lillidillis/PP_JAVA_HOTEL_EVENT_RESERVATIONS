package com.reservation.event.mapper;

import com.reservation.event.dto.HotelRequest;
import com.reservation.event.dto.HotelResponse;
import com.reservation.event.entity.Hotel;
import org.springframework.stereotype.Component;

@Component
public class HotelMapper {

    public Hotel toEntity(HotelRequest request) {
        Hotel hotel = new Hotel();
        hotel.setName(request.name());
        hotel.setCity(request.city());
        hotel.setEmail(request.email());
        return hotel;
    }

    public HotelResponse toResponse(Hotel hotel) {
        return new HotelResponse(
                hotel.getId(),
                hotel.getName(),
                hotel.getCity(),
                hotel.getEmail(),
                hotel.getCreatedAt()
        );
    }
}
