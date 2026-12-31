/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inheritance;

/**
 *
 * @author koket
 */
public abstract class Delivery {
    protected String trackingNumber;
    protected double distanceKm;
    
    public Delivery(String trackingNumber, double distanceKm){
        this.distanceKm = distanceKm;
        this.trackingNumber = trackingNumber;
    }
    public abstract double calculateFee();
    public void printReceipt(){
        System.out.println("Tracking: " + trackingNumber);
        System.out.println("Distance: " + distanceKm + "Km");
        System.out.println("Fee: " + "R" + calculateFee());
    }
}
