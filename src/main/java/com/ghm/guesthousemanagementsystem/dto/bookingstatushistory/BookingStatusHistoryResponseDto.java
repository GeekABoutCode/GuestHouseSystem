package com.ghm.guesthousemanagementsystem.dto.bookingstatushistory;

import com.ghm.guesthousemanagementsystem.enums.BookingStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookingStatusHistoryResponseDto {

    private UUID bookingId;
    private String referenceId;
    private BookingStatus fromStatus;
    private BookingStatus toStatus;
    private LocalDateTime changedAt;
    private String reason;
}
