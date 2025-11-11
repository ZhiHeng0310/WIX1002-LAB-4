/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l4q6;
import java.util.Random;
/**
 *
 * @author User
 */
public class L4Q6 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Random rand = new Random();
        int num = Math.abs(rand.nextInt());
        System.out.println(num);
        System.out.println(String.valueOf(num).length());
    }
    
}
