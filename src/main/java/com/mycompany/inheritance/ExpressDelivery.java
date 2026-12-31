/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.inheritance;

/**
 *
 * @author koket
 */
public class ExpressDelivery extends Delivery{
    
    private double ratePerKm;
    private double expressSurCharge;
    
    public ExpressDelivery (String trackingNumber, double ratePerKm, double distanceKm, double expressSurCharge){
        super(trackingNumber, distanceKm);
        this.ratePerKm = ratePerKm;
        this.expressSurCharge = expressSurCharge;
        
    }
    @Override
    
    public double calculateFee(){
        return (distanceKm * ratePerKm) + expressSurCharge;
    }
}
