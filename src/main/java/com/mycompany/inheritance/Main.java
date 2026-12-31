/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.inheritance;

/**
 *
 * @author koket
 */
public class Main {

    public static void main(String[] args) {
        Delivery d1 = new StandardDelivery("STD-1001", 12, 5);
        Delivery d2 = new ExpressDelivery("EXP-1002", 12, 5, 30);
        
        System.out.println("--Standard Delivery--");
        d1.printReceipt();
        System.out.println("--Express Delivery--");
        d2.printReceipt();
    }
}
