package com.farmerconnect.model;

public class Order {

    private int id;
    private int cropId;
    private int buyerId;
    private int farmerId;
    private int quantity;

    // EXTRA FIELDS from JOIN (for notifications)
    private String buyerName;
    private String cropName;

    // ------------------ GETTERS & SETTERS ------------------ //

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }

    public int getCropId() {
        return cropId;
    }
    public void setCropId(int cropId) {
        this.cropId = cropId;
    }

    public int getBuyerId() {
        return buyerId;
    }
    public void setBuyerId(int buyerId) {
        this.buyerId = buyerId;
    }

    public int getFarmerId() {
        return farmerId;
    }
    public void setFarmerId(int farmerId) {
        this.farmerId = farmerId;
    }

    public int getQuantity() {
        return quantity;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // -------- NEW FIELDS --------

    public String getBuyerName() {
        return buyerName;
    }
    public void setBuyerName(String buyerName) {
        this.buyerName = buyerName;
    }

    public String getCropName() {
        return cropName;
    }
    public void setCropName(String cropName) {
        this.cropName = cropName;
    }
}
