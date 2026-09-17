/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package palandrome;
import javax.swing.*;
/**
 *
 * @author Contributor
 */
public class Palandrome {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String palindrome = JOptionPane.showInputDialog("Enter the word here");
        String plin = "";
        plin = palin(palindrome);
        System.out.println(palindrome);
        System.out.println(plin);
        if (palindrome.equalsIgnoreCase(plin)) {
            System.out.println("This is a palindrome");
        } else {
            System.out.println("This is not a palindrome");
        }
        
        
        
        
    }
    public static String palin (String pal)
    {
    
        
        String reversedword = "";
        for (int i = pal.length()-1; i >= 0; i--) {
            reversedword = reversedword + pal.charAt(i);
        }
      
        
    return reversedword;
    }


}
