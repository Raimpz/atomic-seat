package com.atomicseat.domain;

public class TicketStock {
    private int availableCapacity;

    public TicketStock(int initialCapacity) {
        this.availableCapacity = initialCapacity;
    }

    public void reserve(int quantity) {
        if (this.availableCapacity < quantity) {
            throw new NotEnoughSeatsException("Not enough capacity");
        }
        this.availableCapacity -= quantity;
    }

    public int getAvailableCapacity() {
        return availableCapacity;
    }
}
