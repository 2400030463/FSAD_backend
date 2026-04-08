package com.donation.dto;

public class DonationResponseDTO {

    private Long id;
    private String donationType;
    private String itemName;
    private int quantity;
    private String condition;
    private String status;
    private String imageUrl;   // ← frontend expects this
    private String donorName;  // ← frontend expects this

    public DonationResponseDTO() {}

    public DonationResponseDTO(Long id, String donationType, String itemName,
                                int quantity, String condition, String status,
                                String imageUrl, String donorName) {
        this.id = id;
        this.donationType = donationType;
        this.itemName = itemName;
        this.quantity = quantity;
        this.condition = condition;
        this.status = status;
        this.imageUrl = imageUrl;
        this.donorName = donorName;
    }

    public Long getId() { return id; }
    public String getDonationType() { return donationType; }
    public String getItemName() { return itemName; }
    public int getQuantity() { return quantity; }
    public String getCondition() { return condition; }
    public String getStatus() { return status; }
    public String getImageUrl() { return imageUrl; }
    public String getDonorName() { return donorName; }
}