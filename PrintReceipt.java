package loan;

import java.time.LocalDateTime;

public class PrintReceipt {  
    
    //Loan Approvel Receipt
    //HOME LOAN RECEIPT

    public void getPrint(HomeLoan hl) {

        System.out.println("=========================================================================");
        System.out.println("\t\tVISTA GOLD HOME LOAN MANAGMENT SYSTEM");
        System.out.println("\t\t\t(Ver. 2026.01.5)");
        System.out.println("=========================================================================");
        System.out.print("DATE: " + LocalDateTime.now().format(hl.dt));
        System.out.println("\t\t\tAPPLICATION ID: HL-78429-IND");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println();
        System.out.println("[1] APPLICANT PROFILE");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("Applicant Name\t\t: " + hl.name);
        System.out.println("Employment Status\t: " + hl.employStatus);
        System.out.println("Age\t\t\t: " + hl.age + " years");
        System.out.println("Credit Score (CIBIL)\t: " + hl.cibilScore + hl.cibilMsg);
        System.out.println();
        System.out.println("[2] FINANCIAL ASSESSMENT");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("Net Monthly Income\t: ₹ " + String.format("%,.2f", hl.salary));
        System.out.println("Existing Monthly EMI\t: ₹ " + String.format("%,.2f", hl.existEmi));
        System.out.println("Availabel Surplus\t: ₹ "  + String.format("%,.2f", hl.surplus) + " (FIOR @ 50%)");
        System.out.println("Property Valuation\t: ₹ "  + String.format("%,.2f", hl.propertyCost));
        System.out.println();
        System.out.println("[3] LOAN ELIGIBILITY CALCULATION");
        System.out.println("Requested Loan Amount\t: ₹" + String.format("%,.2f", hl.loan));
        System.out.println("Max Eligible Amount\t: ₹" + String.format("%,.2f", hl.maxEligibleLoan));
        System.out.println("Proposed Surplus\t: 9% p.a. (Fixed)");
        System.out.println("Proposed Tenure\t\t: " + hl.year + " years");
        System.out.println("Estimated Monthly EMI\t: ₹" + String.format("%,.2f", hl.EMI));
        System.out.println();
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("FINAL STATUS\t\t: [ APPROVED ]");
        System.out.println("-------------------------------------------------------------------------");

        // message printing
        System.out.println("CONGRATULATIONS!");
        System.out.println("Your Home Loan application has been PRE-APPROVED based on your \n" +
                "excellent credit score and income-to-debt ratio.");
        System.out.println();
        System.out.println("* Next Steps:");
        System.out.println("1. Upload Property Documents (Legal & Technical)");
        System.out.println("2. Physical Verification scheduled in 24-48 hours.");
        System.out.println("3. Processing Fee (0.5% + GST) to be paid at disbursal.");
        System.out.println();
        System.out.println("=========================================================================");
        System.out.println("\tThis is a computer-generated report. No signature required.");
        System.out.println("=========================================================================");

    }

    //Loan Denied Receipt

    public void getDeniedDetail(HomeLoan hl) {

        System.out.println("=========================================================================");
        System.out.println("\t\tVISTA GOLD HOME LOAN MANAGMENT SYSTEM");
        System.out.println("\t\t\t(Ver. 2026.01.5)");
        System.out.println("=========================================================================");
        System.out.print("DATE: " + LocalDateTime.now().format(hl.dt));
        System.out.println("\t\t\tAPPLICATION ID: HL-78429-IND");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println();
        System.out.println("[1] APPLICANT PROFILE");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("Applicant Name\t\t\t: " + hl.name);
        System.out.println("Employment Status\t\t: " + hl.employStatus);
        System.out.println("Age\t\t\t\t: " + hl.age + " years");
        System.out.println("Credit Score (CIBIL)\t\t: " + hl.cibilScore + hl.cibilMsg);
        System.out.println();
        System.out.println("[2] FINANCIAL PROFILE");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("Net Monthly Income\t\t: ₹ " + String.format("%,.2f", hl.salary));
        System.out.println("Existing Monthly EMI\t\t: ₹ " + String.format("%,.2f", hl.existEmi));
        System.out.println("Available Surplus\t\t: ₹ " + String.format("%,.2f", hl.surplus) + " (FOIR @ 50%)");
        System.out.println("Property Valuation\t\t: ₹ " + String.format("%,.2f", hl.propertyCost));
        System.out.println();
        System.out.println("[3] ELIGIBILITY REVIEW & DECISION");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("Requested Loan Amount\t\t: ₹ " + String.format("%,.2f", hl.loan));
        System.out.println("Max Eligible Amount\t\t: ₹ " + String.format("%,.2f", hl.maxEligibleLoan));
        System.out.println("Assessment Result\t\t: CRITERIA NOT MET");
        System.out.println("Primary Reason\t\t\t: " + hl.reason);
        System.out.println();
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("FINAL STATUS\t\t\t: [ DENIED / REJECTED ]");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println();
        System.out.println("WE REGRET TO INFORM YOU...");
        System.out.println(
                "Your Home Loan application could not be approved at this time.\nThe decision is based on our internal credit policy and risk assessment guidelines.");
    }


    void getInfo(PersonalLoan pl){

        System.out.println("=========================================================================");
        System.out.println("\t\tVISTA GOLD HOME LOAN MANAGMENT SYSTEM");
        System.out.println("\t\t\t(Ver. 2026.01.5)");
        System.out.println("=========================================================================");
        System.out.print("DATE: " + LocalDateTime.now().format(pl.dtf));
        System.out.println("\t\t\tAPPLICATION ID: HL-78429-IND");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println();
        System.out.println("[1] APPLICANT PROFILE");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("Applicant Name\t\t: " + pl.name);
        System.out.println("Age\t\t\t: " + pl.age + " years");
        System.out.println("Credit Score (CIBIL)\t: " + pl.cibilScore + pl.cibilMsg);
        System.out.println("Employment Company\t\t: " + pl.companyName + pl.companyType);
        System.out.println("Loan Purpose\t\t: " + pl.purpose);
        System.out.println();
        System.out.println("[2] FINANCIAL ASSESSMENT");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("Monthly Net Salary\t: ₹ " + String.format("%,.2f", pl.mSalary));
        System.out.println("Existing Monthly EMI\t: ₹ " + String.format("%,.2f", pl.existEMI));
        System.out.println("Available FOIR Cap\t: ₹ " + String.format("%, .2f", pl.surplus) + " (50% of Income");
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("[3] ELIGIBILITY & CALCULATION");
        System.out.println("Status\t\t\t: [ APPROVED ]");
        System.out.println("Requested Amount\t: ₹ " + String.format("%, .2f" , pl.loan));
        System.out.println("Annual Intrest Rate: " + pl.intrest);
        System.out.println("Tenure\t\t\t\t: " + pl.year + " years");
        System.out.println("Monthly EMI\t\t: ₹ " + String.format("%, .2f", pl.EMI));
        System.out.println("-------------------------------------------------------------------------");
        System.out.println("\t\t\tThis report is generated by Computer.");
        System.out.println("=========================================================================");
    }

}
