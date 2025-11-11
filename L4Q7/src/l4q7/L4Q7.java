/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l4q7;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class L4Q7 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.print("Enter principle ammount: ");
        double P = input.nextDouble();
        System.out.print("Enter interest in %: ");
        double i = input.nextDouble();
        System.out.print("Enter total number of month(s): ");
        double N = input.nextInt();
        
        double M = (P * (i/(12*100)))/(1-Math.pow(1+(i/(12*100)),-N));
        double total_interest = 0;
        
        System.out.println("Month\tMonthly Payment\t\tPrinciple\tInterest\tUnpaid Balance\t\tTotal Interest");
        for (int j=1;j<=N;j++){
            double C = M * Math.pow(1+(i/(12*100)),-(1+N-j));
            double L = M - C;
            double R = (L/(i/(12*100)))-C;
            total_interest += L;
            System.out.printf(j+"\t%.2f\t\t\t%.2f\t\t%.2f\t\t%.2f\t\t\t%.2f\n",M,C,L,R,total_interest);
        }
  } 
}
