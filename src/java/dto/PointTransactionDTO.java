/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import java.sql.Timestamp;

/**
 *
 * @author Admin
 */
public class PointTransactionDTO {

    private int pointTransactionID;
    private int customerID;
    private Integer bookingID;
    private int pointsChanged;
    private String transactionType;
    private Timestamp expiryDate;
    private String description;
    private Timestamp createdAt;

    public PointTransactionDTO() {
    }

    public int getPointTransactionID() {
        return pointTransactionID;
    }

    public void setPointTransactionID(int pointTransactionID) {
        this.pointTransactionID = pointTransactionID;
    }

    public int getCustomerID() {
        return customerID;
    }

    public void setCustomerID(int customerID) {
        this.customerID = customerID;
    }

    public Integer getBookingID() {
        return bookingID;
    }

    public void setBookingID(Integer bookingID) {
        this.bookingID = bookingID;
    }

    public int getPointsChanged() {
        return pointsChanged;
    }

    public void setPointsChanged(int pointsChanged) {
        this.pointsChanged = pointsChanged;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }

    public Timestamp getExpiryDate() {
        return expiryDate;
    }

    public void setExpiryDate(Timestamp expiryDate) {
        this.expiryDate = expiryDate;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }
    
    
}
