package com.campus.registry;

public class Claim {
    private final int id, itemId;
    private final String claimant, details, status, submittedOn;

    public Claim(int id, int itemId, String claimant, String details, String status, String submittedOn) {
        this.id = id;
        this.itemId = itemId;
        this.claimant = claimant;
        this.details = details;
        this.status = status;
        this.submittedOn = submittedOn;
    }

    public int getId() { return id; }
    public int getItemId() { return itemId; }
    public String getClaimant() { return claimant; }
    public String getDetails() { return details; }
    public String getStatus() { return status; }
    public String getSubmittedOn() { return submittedOn; }
}
