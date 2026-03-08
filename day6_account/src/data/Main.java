package data;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Account[] acc = new Account[5];

        for(int i = 0; i < acc.length; i++) {

            System.out.println("Enter Account Type");
            System.out.println("1. Savings");
            System.out.println("2. Recurring");

            int type = sc.nextInt();

            System.out.println("Enter Acc No:");
            int accno = sc.nextInt();

            System.out.println("Enter Name:");
            String name = sc.next();

            System.out.println("Enter Balance:");
            double balance = sc.nextDouble();

            if(type == 1) {

                acc[i] = new SavingsAccount(accno, name, balance);

            } else {

                System.out.println("Enter Installment Amount:");
                double inst = sc.nextDouble();

                System.out.println("Enter No Of Installments:");
                int n = sc.nextInt();

                acc[i] = new RecurringAccount(accno, name, balance, inst);
            }

            System.out.println("Enter Withdraw Amount:");
            double amt = sc.nextDouble();

            acc[i].withdraw(amt);
        }

        System.out.println("\n----Account Details----");

        for(Account a : acc) {
            a.display();
        }

        sc.close();
    }	
}


