package com.oops.inheritance;

public class PersonalLoan extends LoanImpl {

    public void personalloandocinfo() {
        System.out.println("All documents verified!");
    }

    public static void main(String[] args) {

        System.out.println("Welcome to ***** bank");

        PersonalLoan p1 = new PersonalLoan();

        double salary = p1.getCustomerSalary();
        int age = p1.getage();
        int cibil = p1.getCibilScore();

        if(salary >= 1000000 && age >= 23 && age <= 60
                && cibil >= 650 && cibil <= 900) {

            System.out.println("Congratulations!! You are Eligible for Personal Loan");

            double roi = p1.getROI(cibil, 9.0);

            System.out.println("Your Rate Of Interest is : " + roi);
        }
        else {
            System.out.println("You are Not eligible for personal loan!!");
            System.out.println("Sorry for inconvenience! Your loan got rejected!");
        }
    }
}