package com.company.busbooking;

public class Payment {

    private final PaymentMode mode;
    private final PaymentStatus status;
    private final String reference;

    public Payment(PaymentMode mode, PaymentStatus status, String reference) {
        this.mode = mode;
        this.status = status;
        this.reference = reference;
    }

    public PaymentMode getMode() { return mode; }
    public PaymentStatus getStatus() { return status; }
    public String getReference() { return reference; }
}