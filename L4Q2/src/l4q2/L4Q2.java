/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l4q2;
import java.util.Scanner;
/**
 *
 * @author User
 */
public class L4Q2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter an Integer:");
        int num = sc.nextInt();
        int sum = 0;
        //10 = 1 1+2 1+2+3 ...1+2+3+4+5+6+7+8+9+10
        for (int i = 1;i<=num;i++){
            int total = 0;
            for (int j = 1; j<=i;j++){
                total = total + j;
            }
            sum = sum + total;  
        }
        System.out.println("Total:"+sum);
    }
    
}
