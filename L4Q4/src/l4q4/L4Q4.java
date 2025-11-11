/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l4q4;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class L4Q4 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.print("Enter year:");
        int year = input.nextInt();
        System.out.print("Enter the first day of the year(0:Sunday,1:Monday,2:Tuesday...):");
        int first_day = input.nextInt();
        
        month("May",year,getStartDay(year,5,first_day),31);
        month("August",year,getStartDay(year,8,first_day),31);
    }
    
    public static boolean leapyear(int year){
        return(year%400==0)||(year%4==0 && year%100!=0);
    }
   
    public static int getStartDay(int year,int month,int first_day){
        int days = 0;
        int [] dayMonth = {31,(leapyear(year)? 29:28),31,30,31,30,31,31,30,31,30,31};
        
        for (int i = 0;i<month-1;i++){
            days += dayMonth[i];
        }
        return (first_day+days)%7;
    }
    
    public static void month(String monthName,int year,int startDay,int numDays){
        System.out.println("\n\n\t\t     "+monthName+" "+year);
        System.out.println("---------------------------------------------------");
        System.out.println("Sun\tMon\tTues\tWed\tThu\tFri\tSat");
        
        for (int i = 0;i < startDay;i++){
            System.out.print("\t");
        }
        
        for (int day=1;day<=numDays;day++){
            System.out.print(day+"\t");
            if ((day+startDay)%7==0){
                System.out.println();
            }
        }
  }
}
