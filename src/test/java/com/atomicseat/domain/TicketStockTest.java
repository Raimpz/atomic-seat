package com.atomicseat.domain;

import org.junit.jupiter.api.Test;

import com.atomicseat.domain.NotEnoughSeatsException;
import com.atomicseat.domain.TicketStock;

import static org.junit.jupiter.api.Assertions.*;

class TicketStockTest {

    @Test
    void shouldDecreaseCapacity_WhenReservationIsSuccessful() {
        // Arrange
        TicketStock stock = new TicketStock(100);

        // Act
        stock.reserve(10);

        // Assert
        assertEquals(90, stock.getAvailableCapacity());
    }

    @Test
    void shouldThrowException_WhenNotEnoughSeats() {
        // Arrange
        TicketStock stock = new TicketStock(5);

        // Act & Assert
        assertThrows(NotEnoughSeatsException.class, () -> {
            stock.reserve(10);
        });
    }
}