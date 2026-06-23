package org.car.dao;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

@Entity
public class Car {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;

    private String Brand;
    private String Model;
    private int year;
    private String color;
    private double Price;

    @Column(length = 1000)
    private String description;

    @Column(length = 2000)
    private String ownershipHistory;   

    private int sellerId;

    private int status;

    @Temporal(TemporalType.DATE)
    private Date created;

    @Temporal(TemporalType.DATE)
    private Date modified;

    public int getId() 
    { return id; 
    }
    public void setId(int id) 
    { this.id = id;
    
    }

    public String getBrand() { return Brand; }
    public void setBrand(String brand) { Brand = brand; }

    public String getModel() { return Model; }
    public void setModel(String model) { Model = model; }

    public int getYear() { return year; }
    public void setYear(int year) { this.year = year; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public double getPrice() { return Price; }
    public void setPrice(double price) { Price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getOwnershipHistory() { return ownershipHistory; }
    public void setOwnershipHistory(String ownershipHistory) { this.ownershipHistory = ownershipHistory; }

    public int getSellerId() { return sellerId; }
    public void setSellerId(int sellerId) { this.sellerId = sellerId; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }

    public Date getCreated() { return created; }
    public void setCreated(Date created) { this.created = created; }

    public Date getModified() { return modified; }
    public void setModified(Date modified) { this.modified = modified; }
}