package org.example;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1 for upi,2 for cc,3 for dc");
        int choice =sc.nextInt();

        PaymentService ps=PaymentFactory.getPaymentServic(choice);
        //constructer injection
        //dependency injection via constructor

        ExpenseManager em=new ExpenseManager(ps);
        em.payRent(8500);
        em.payElectricityBill(400);
        em.rechargeMobile(200);
    }
}