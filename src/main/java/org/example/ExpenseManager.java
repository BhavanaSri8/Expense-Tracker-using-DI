package org.example;

public class ExpenseManager {


    private PaymentService paymentService ;
    private EmailService eService =new EmailService();


    //how to achieve loose coupling using dependency injection in java...
    public ExpenseManager(PaymentService upiPaymentService) {
        this.paymentService = upiPaymentService;
    }

    public void payRent(double amount){
        eService.notification("Going to pay rent");
        paymentService.pay(amount);
    }

    public void rechargeMobile(double amount){
        eService.notification("Going to recharge mobile");
        paymentService.pay(amount);
    }

    public void payElectricityBill(double amount){
        eService.notification("Going to electricity bill");
        paymentService.pay(amount);
    }

}
