package automation;
import java.util.Scanner;

public class IT_Calculator {

    public static void main(String[] args){
        double taxableIncome;
        System.out.println("Enter your salary to decide which slab you will fall under");
        Scanner scanner = new Scanner(System.in);
       taxableIncome = scanner.nextDouble();
       IT_Calculator itCalculator = new IT_Calculator();
      itCalculator.calculateTax(taxableIncome);
    scanner.close();

    }
        public void calculateTax(Double taxableIncome){
        double taxPaidPerYear=0;
        double taxPayablePerMonth;
        if(taxableIncome <= 25000){
            taxPaidPerYear = 0;
        }
        else if (taxableIncome <=50000){
            taxPaidPerYear = taxableIncome*0.10;
        }
        else {
            taxPaidPerYear = taxableIncome*0.30;
        }
        taxPayablePerMonth = taxPaidPerYear/12;
        System.out.println("Tax paid per Year  " +taxPaidPerYear);
        System.out.println("Tax paid per Month  " +taxPayablePerMonth);


    }
    
}
