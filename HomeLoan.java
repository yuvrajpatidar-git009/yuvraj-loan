package loan;

import java.util.Scanner;
import java.time.*;
import java.time.format.DateTimeFormatter;

public class HomeLoan {

    Scanner sc = new Scanner(System.in);
    
    // importing current date and time
    LocalDate date = LocalDate.now();
    LocalTime time = LocalTime.now();

    // change in proper format
    DateTimeFormatter dt = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm");

    // creating variables
    protected String name;
    protected double salary;
    protected int cibilScore;
    String cibilMsg; // to print Cibil Score Message
    protected String employStatus;
    protected String propertyType;
    protected double propertyCost;
    protected int downP;
    protected int age;
    protected int year;
    double down;
    double loan;
    double EMI;
    String reason;
    double existEmi;
    double maxEligibleLoan;
    double surplus;
    char ans; // for submit and cancelled application

    // taking detail of person
    public void setDetails() {

        System.out.println("==============================================");
        System.out.println("\t\tAPPLICATION FORM FOR HOME LOAN LOAN");
        System.out.println("==============================================");
        System.out.println();
        System.out.println("------------------SECTION-1------------------");
        System.out.println();
        System.out.print("Enter your name: ");
        name = sc.nextLine();

        System.out.print("Enter your age: ");
        age = sc.nextInt();

        System.out.print("Enter CIBIL score: ");
        cibilScore = sc.nextInt();

        System.out.println("Enter your Employment Status (Salaried/business):");
        employStatus = sc.next();

        System.out.println();
        System.out.println("------------------SECTION-2------------------");
        System.out.println();

        System.out.print("Enter Monthly income: ");
        salary = sc.nextDouble();

        System.out.print("Enter existing EMI: ");
        existEmi = sc.nextDouble();

        System.out.println();
        System.out.println("------------------SECTION-3------------------");
        System.out.println();

        System.out.print("Enter property cost: ");
        propertyCost = sc.nextDouble();

        System.out.print("Enter Property Type (plot/House): ");
        propertyType = sc.next();

        System.out.print("Enter your Down Payment: ");
        downP = sc.nextInt();

        System.out.println("Enter tenure (5 to 30) years");
        year = sc.nextInt();

        System.out.println("Submit (y/n)");
        ans = sc.next().charAt(0);
    }

    public void calculateResult() {

        // taking decision to cancel or No
        if (ans == 'n' || ans == 'N') {
            System.out.println("Application cancelled by User.");
            return;
        }

        loan = propertyCost - downP; // loan decide

        // emi calculation
        double annualRate = 0.09 / 12;
        int months = year * 12;

        EMI = (loan * annualRate * Math.pow((1 + annualRate), months))
                / (Math.pow((1 + annualRate), months) - 1);


        // Compare existing vs new EMI for affordability
        double maxCapacity = salary * 0.6;
        surplus = maxCapacity - existEmi;

        // downpayment calculate
        if (propertyType.equalsIgnoreCase("plot")) {
            down = propertyCost * 0.3;

        } else if (propertyType.equalsIgnoreCase("house")) {
            down = propertyCost * 0.2;
        }

        // Max Eligible Loan Calculation

        maxEligibleLoan = surplus * (Math.pow(1 + annualRate, months) - 1)
                / (annualRate * Math.pow(1 + annualRate, months));

        // Cibil Score Message

        if (cibilScore <= 900 && cibilScore >= 800) {
            cibilMsg = "(Excellent)";
        } else if (cibilScore < 800 && cibilScore >= 750) {
            cibilMsg = "(Very Good)";
        } else if (cibilScore < 750 && cibilScore >= 700) {
            cibilMsg = "(Good)";
        } else if (cibilScore < 700 && cibilScore >= 650) {
            cibilMsg = "(Threshold)";
        } else if (cibilScore < 650 && cibilScore >= 300) {
            cibilMsg = "(Below Threshold)";
        }

        PrintReceipt pr = new PrintReceipt();

        // Check Eiligybility
        if (age > 65) {
            reason = "Applicant age is above the eligible limit";
            pr.getDeniedDetail(this);
            return;
        }

        if (age < 25) {
            reason = "Applicant age is either below the age limit";
            pr.getDeniedDetail(this);
            return;
        }

        if (salary < 25000) {
            reason = "Monthly salary is less than the minimum requirement of ₹25,000.";
            pr.getDeniedDetail(this);
            return;
        }

        if (cibilScore < 700) {
            reason = "CIBIL score is below the required threshold of 700.";
            pr.getDeniedDetail(this);
            return;
        }

        if ((int) down > downP) {

            reason = "A minimum down payment of " + (int) down + " is mandatory.";
            pr.getDeniedDetail(this);
            return;
        }

        if (surplus <= EMI) {
            reason = "Total monthly obligations exceed 50% of your net income (FOIR limit).";
            pr.getDeniedDetail(this);
            return;
        }

        if((!"salaried".equalsIgnoreCase(employStatus) || "business".equalsIgnoreCase(employStatus))){
            reason = "Invalid Employment Status";
            pr.getDeniedDetail(this);
            return;
        }

        if((!"plot".equalsIgnoreCase(propertyType) || "house".equalsIgnoreCase(propertyType))){
            reason = "invalid Property Type";
            pr.getDeniedDetail(this);
            return;
        }
        pr.getPrint(this);
    }
}