/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inheritance;

/**
 *
 * @author koket
 */
public class StandardDelivery extends Delivery {
    private double ratePerKm;
    
    public StandardDelivery(String trackingNumber, double distanceKm, double ratePerKm){
        super(trackingNumber, distanceKm);
        this.ratePerKm = ratePerKm;
    }
    @Override
    public double calculateFee(){
        return distanceKm * ratePerKm;
    }
}
