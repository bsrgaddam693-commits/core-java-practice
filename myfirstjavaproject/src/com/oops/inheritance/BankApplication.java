package com.oops.inheritance;

import java.util.Scanner;

public class BankApplication {

	public static void main(String[] args) {



        Scanner sc = new Scanner(System.in);

        System.out.println("Welcome to ***** Bank");

        System.out.println("1. Personal Loan");
        System.out.println("2. Car Loan");
        System.out.println("3. Home Loan");
        System.out.println("4. Gold Loan");

        System.out.println("Enter your choice:");
        int choice = sc.nextInt();

        LoanImpl loan = null;

        double minSalary = 0;
        int minAge = 21;
        double baseROI = 0;

        switch(choice) {

            case 1:
                loan = new PersonalLoan();
                minSalary = 1000000;
                minAge = 23;
                baseROI = 9.0;
                break;

            case 2:
                loan = new CarLoan();
                minSalary = 500000;
                minAge = 21;
                baseROI = 8.5;
                break;

            case 3:
                loan = new HomeLoan();
                minSalary = 600000;
                minAge = 21;
                baseROI = 8.0;
                break;

            case 4:
                loan = new GoldLoan();
                minSalary = 200000;
                minAge = 18;
                baseROI = 9.5;
                break;

            default:
                System.out.println("Invalid choice!");
                sc.close();
                return;
        }

        double salary = loan.getCustomerSalary();
        int age = loan.getage();
        int cibil = loan.getCibilScore();

        if(salary >= minSalary && age >= minAge
                && age <= 60 && cibil >= 650 && cibil <= 900) {

            System.out.println("Congratulations!! You are Eligible!");

            double roi = loan.getROI(cibil, baseROI);

            System.out.println("Your Rate Of Interest is : " + roi);

            switch(choice) {

                case 1:
                    ((PersonalLoan)loan).personalloandocinfo();
                    break;

                case 2:
                    ((CarLoan)loan).CarLoandocInfo();
                    break;

                case 3:
                    ((HomeLoan)loan).homeloandocinfo();
                    break;

                case 4:
                    ((GoldLoan)loan).GoldLoandocInfo();
                    break;
            }

        } else {

            System.out.println("Sorry! You are Not Eligible for Loan.");
        }

        sc.close();
    }



	}


