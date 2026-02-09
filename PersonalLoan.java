package loan;

import java.util.Scanner;
import java.time.format.DateTimeFormatter;

public class PersonalLoan {

    Scanner sc = new Scanner(System.in);

    //set date in correct format
    DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy , HH:mm");

    protected String name;
    protected int age;
    protected int cibilScore;
    protected String cibilMsg;
    protected String companyName;
    protected String companyType;
    protected int workExp;
    protected double mSalary;
    protected double existEMI;
    protected double EMI;
    protected double maxCapacity;
    protected double maxEligibleLoan;
    protected double intrest;
    protected double surplus;
    protected int multiplier;
    protected double annualRate;
    protected double loan;
    protected int year;
    protected int months;
    protected String purpose;
    protected char ans;
    protected String reason;
    protected boolean inNTC;

    void setInfo(){ 
    
    System.out.println("==========================================================");
    System.out.println("\t\tVISTA GOLD PERSONAL LOAN - APPLICATION FORM");
    System.out.println("==========================================================");
    System.out.println("\t\t\t[SECTION 1: APPLICANT PROFILE ]");
    System.out.println("----------------------------------------------------------");
    System.out.print("Enter your full name: ");
    name = sc.nextLine();
    System.out.print("enter your age: ");
    age = sc.nextInt();
    System.out.print("Enter CIBIL Score (-1 if NTC): ");
    cibilScore = sc.nextInt();
    sc.nextLine();  //to clear buffer
    System.out.println("----------------------------------------------------------");
    System.out.println("[ SECTION 2: EMPLOYMENT & STABILITY");
    System.out.println("----------------------------------------------------------");
    System.out.print("Enter company name: ");
    companyName = sc.nextLine();
    System.out.print("Company Category (MNC/Pvt/Govt)  : ");
    companyType = sc.next();
    System.out.print("Total work experience: ");
    workExp = sc.nextInt();

    System.out.println("----------------------------------------------------------");

    System.out.println("[ SECTION 3: FINANCIAL ASSESSMENT ]");
    System.out.println("----------------------------------------------------------");
    System.out.print("Monthly Net Salary (In-hand): ");
    mSalary = sc.nextDouble();

    System.out.print("Currently Monthly EMIs (if any)  : ");
    existEMI = sc.nextDouble();

    System.out.println("----------------------------------------------------------");

    System.out.println("[ SECTION 4: LOAN REQUIREMENT ]");
    System.out.println("----------------------------------------------------------");
    System.out.print("Requested Loan Amount: ");
    loan = sc.nextDouble();

    System.out.print("Loan Tenure (1 to 5 Years): ");
    year = sc.nextInt();
    sc.nextLine(); //buffer clear

    System.out.print("Purpose of Loan\n(Medical/Wedding/Travel): ");
    purpose = sc.nextLine();

    System.out.println("----------------------------------------------------------");
    System.out.print("Submit Application? (y/n): ");
    ans = sc.next().charAt(0);
    
    System.out.println("----------------------------------------------------------");

    }


    void calculate(){

        PrintReceipt pr = new PrintReceipt();

        //converting years into months
        months = year * 12;

        if(companyType.equalsIgnoreCase("Govt")){
            intrest = 10.75;
            maxEligibleLoan = mSalary * 22;
            annualRate = 0.1075 / 12;   //Intrest = 10.75%

        }else if(companyType.equalsIgnoreCase("Pvt")){
            intrest = 13;
            maxEligibleLoan = mSalary * 15;
            annualRate = 0.13 / 12; //Intrest = 13%
        }else if(companyType.equalsIgnoreCase("MNC")){
            intrest= 11.50;
            maxEligibleLoan = mSalary * 20;
            annualRate = 0.1150 / 12;   //Intrest = 11.50%
        }

        //For NTC
        if(cibilScore == -1){
            System.out.println("Note: New to credit (NTC) profile detected. Manual verification required.");
             
            if(companyType.equalsIgnoreCase("Govt")){
            intrest = 12.5;
            maxEligibleLoan = mSalary * 18;
            annualRate = 0.125 / 12;    //Intrest = 12.5%
            cibilMsg = " (NTC - Goverment Employee)";

        }else if(companyType.equalsIgnoreCase("MNC")){
            intrest = 14;
            maxEligibleLoan = mSalary * 15;
            annualRate = 0.14 / 12; //Intrest = 14%
            cibilMsg = " (NTC - Corporate Class)";
        }else if(companyType.equalsIgnoreCase("Pvt")){
           reason = "Unsecured loans for New-to-Credit applicants are only available for MNC or Government employees.";

        }
        }

        //calculate emi by formula
        EMI = (loan * annualRate * Math.pow((1 + annualRate), months))
                / (Math.pow((1 + annualRate) , months) - 1);

        maxCapacity = mSalary * 0.5;

        surplus = maxCapacity - existEMI;

        if(ans == 'n' || ans == 'N'){
            reason = "Application cancelled by User";
            return;
        }

        if(cibilScore != -1 && cibilScore < 700){
            reason = "CIBIL score is low. Minimum 700 required for existing borrowers.";
            return;
        }

        if(surplus > EMI){
            reason = "Total monthly obligations exceed 50% of your net income (FOIR limit).";
            return;
        }

        if(age > 60){
            reason = "Applicant age is above the eligible limit";
            return;
        }

        if(age < 21){
            reason = "Applicant age is either below the age limit";
            return;
        }

        if(loan > maxEligibleLoan){
            reason = "your loan amount is above your maximum eligible loan";
            return;
        }

        pr.getInfo(this);
    }
}