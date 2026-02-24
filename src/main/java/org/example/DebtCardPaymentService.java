package org.example;

public class DebtCardPaymentService implements PaymentService{
    public void pay(double amount) {
        System.out.println("payment of Rs." + amount + " was made using debit card payment!!!");
    }
}
