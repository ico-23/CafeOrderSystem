/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ICE
 */
public class Payment {
    String paymentMethod;
    double amountReceived;
    double changeDue;
    
    public void processPayment (double total){
        changeDue = amountReceived - total;
    }
    
    public void displayPaymentInfo(){
        System.out.println("Payment method: " + paymentMethod);
        System.out.println("Change due: " + changeDue);
    }
}
