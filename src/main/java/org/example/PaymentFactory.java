package org.example;

public class PaymentFactory {
    private static UPIPaymentService upi=new UPIPaymentService();
    private static DebtCardPaymentService db=new DebtCardPaymentService();
    private static CreditCardPaymentService cc=new CreditCardPaymentService();
    public static PaymentService getPaymentServic(int choice){
        switch (choice){
            case 1:
                return upi;
            case 2:
                return cc;
            case 3:
                return db;
        }
        return null;
    }
}
