package com.klef.fsad.exam.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.util.Date;

@Entity
public class Delivery 
{
    @Id
    private Integer deliveryId;  // MUST be manually provided

    private String name;
    private Date deliveryDate;
    private String status;
    private String address;
    private String contact;

    // Constructors
    public Delivery() {}

    public Delivery(Integer deliveryId, String name, Date deliveryDate, String status, String address, String contact) {
        this.deliveryId = deliveryId;
        this.name = name;
        this.deliveryDate = deliveryDate;
        this.status = status;
        this.address = address;
        this.contact = contact;
    }

    // Getters and Setters
    public Integer getDeliveryId() {
        return deliveryId;
    }

    public void setDeliveryId(Integer deliveryId) {
        this.deliveryId = deliveryId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Date getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Date deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }
}