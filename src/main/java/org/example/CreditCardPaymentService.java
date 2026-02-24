package org.example;

public class CreditCardPaymentService implements PaymentService{
    public void pay(double amount) {
        System.out.println("payment of Rs." + amount + " was made using credit card payment!!!");
    }
}
