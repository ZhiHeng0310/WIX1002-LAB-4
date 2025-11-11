/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package l4q5;
import java.util.Random;
/**
 *
 * @author User
 */
public class L4Q5 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Random rand = new Random();
        int score1 = 0;
        int score2 = 0;
        int i = 1;
        
        while (score1<=100 && score2<=100){
            int dice1 = rand.nextInt(6)+ 1;
            int dice2 = rand.nextInt(6)+ 1;
            System.out.println("Round "+i+":");
            
            score1 += dice1;
            System.out.println("Player 1:"+dice1);
            
            while (dice1 == 6){
                System.out.println("Player 1 gets to roll the dice again!");
                dice1 = rand.nextInt(6)+ 1;
                score1 += dice1;
                System.out.println("Player 1:"+dice1);
            }
            
            System.out.println();
            
            score2 += dice2;
            System.out.println("Player 2:"+dice2);
            
            while (dice2 == 6){
                System.out.println("Player 2 gets to roll the dice again!");
                dice2 = rand.nextInt(6)+ 1;
                score2 += dice2;
                System.out.println("Player 2:"+dice2);
            }
            
            System.out.println();
            
            System.out.println("Acummulate point:");
            System.out.println("Player 1:"+score1);
            System.out.println("Player 2:"+score2);
            System.out.println("---------------------");
            i++;
        }
        
        if (score1>score2){
            System.out.println("Player 1 wins!");
        }
        else if(score2>score1){
            System.out.println("Player 2 wins!");
        }
        else{
            System.out.println("It's a draw!");
        }
    }
    
}
