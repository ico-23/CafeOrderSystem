/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ICE
 */
public class Order {
    int orderNumber;
    double totalAmount;
    
    public void calculateTotal(){
        totalAmount = 200.00;
    }
    
    public void printReceipt(){
        System.out.println("Order no." + orderNumber + " - Total: P" + totalAmount);
    }
}
