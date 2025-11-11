/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l4q3;
import java.util.*;
/**
 *
 * @author User
 */
public class L4Q3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        ArrayList<Integer> scores = new ArrayList<>();
        System.out.print("Enter a score [negative score to quit]:");
        int num = input.nextInt();
        while (num>0){
            scores.add(num);
            System.out.print("Enter a score [negative score to quit]:");
            num = input.nextInt();
        }
        // Calculate min, max, average
        double min = scores.get(0);
        double max = scores.get(0);
        double sum = 0;
        double square = 0;
        int n = scores.size();
        for (double s : scores) {
            if (s < min) min = s;
            if (s > max) max = s;
            sum += s;
            square += Math.pow(s,2);
        }

        double average = sum / n;
   
        // Calculate standard deviation
        double stdDev = Math.sqrt((square-(Math.pow(sum,2)/n))/ (n-1));
        
        System.out.println("Minimum score: "+min);
        System.out.println("Maximum score: "+max);
        System.out.println("Average score: "+String.format("%.2f", average));
        System.out.println("Standard Deviation: "+String.format("%.2f",stdDev));
    }
    
}
