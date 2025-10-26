package com.ghm.guesthousemanagementsystem.controller;

import com.ghm.guesthousemanagementsystem.entity.Room;
import com.ghm.guesthousemanagementsystem.service.BookingRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/booking-rooms")
@PreAuthorize("hasRole('ADMIN')")
@RequiredArgsConstructor
public class BookingRoomController {

    private final BookingRoomService bookingRoomService;

    @GetMapping("/{bookingId}")
    public ResponseEntity<List<Room>> getRoomsByBookingId(@PathVariable UUID bookingId){
        List<Room> rooms = bookingRoomService.getRoomsByBookingId(bookingId);
        return ResponseEntity.ok(rooms);
    }

    @GetMapping
    public ResponseEntity<Map<UUID, List<Room>>> mapRoomsByBookingIds(@RequestParam List<UUID> bookingIds){
        Map<UUID, List<Room>> maps = bookingRoomService.mapRoomsByBookingIds(bookingIds);
        return ResponseEntity.ok(maps);
    }
}
