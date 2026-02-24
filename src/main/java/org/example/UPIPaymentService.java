package org.example;

public class UPIPaymentService implements PaymentService{
    public void pay(double amount) {
        System.out.println("payment of Rs." + amount + " was made using UPI payment!!!");
    }
}
