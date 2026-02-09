package loan;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    HomeLoan hl = new HomeLoan();
    PersonalLoan pl = new PersonalLoan();

    while(true){

    System.out.println("~~~~~~~~~~~~~~~Welcome in our Bank~~~~~~~~~~~~~~~");

    System.out.println("1. Personal Loan");
    System.out.println("2. Home Loan");
    System.out.println("3. Education Loan");
    System.out.println("4. Exit");
    System.out.println("Select your loan type");
    String select = sc.next();

    switch(select){

        case "1": pl.setInfo();
                  pl.calculate();
        break;

        case "2": hl.setDetails();
                hl.calculateResult();

            break;

        case "3":
            break;

        case "4":
            System.out.println("Thankyou for visit!");
            break;

        default:
            System.out.println("select right choice");
            break;
    }

    if("1".equalsIgnoreCase(select) || "2".equalsIgnoreCase(select) || "3".equalsIgnoreCase(select) || "4".equalsIgnoreCase(select)){
        break;
    }
}

        sc.close();
    }
}