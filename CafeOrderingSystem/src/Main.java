/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ICE
 */
public class Main {
    public static void main(String[] args){
        // Create a customer
        Customer customer = new Customer();
        customer.name = "Lina";
        customer.contactNumber = "09171234567";
        customer.placeOrder();

        // Create an order
        Order order = new Order();
        order.orderNumber = 1;
        order.calculateTotal();
        order.printReceipt();

        // Create a payment
        Payment payment = new Payment();
        payment.paymentMethod = "Cash";
        payment.amountReceived = 500;
        payment.processPayment(order.totalAmount);
        payment.displayPaymentInfo();
    }
}
