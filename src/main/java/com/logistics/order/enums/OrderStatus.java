package com.logistics.order.enums;

public enum OrderStatus {

    CREATED,
    PICKED_UP,
    IN_TRANSIT,
    OUT_FOR_DELIVERY,
    DELIVERED,
    CANCELLED;

    public boolean canTransitionTo(OrderStatus next) {
        return switch (this) {
            case CREATED         -> next == PICKED_UP || next == CANCELLED;
            case PICKED_UP       -> next == IN_TRANSIT || next == CANCELLED;
            case IN_TRANSIT      -> next == OUT_FOR_DELIVERY || next == CANCELLED;
            case OUT_FOR_DELIVERY -> next == DELIVERED || next == CANCELLED;
            case DELIVERED, CANCELLED -> false; // terminal states
        };
    }
}
