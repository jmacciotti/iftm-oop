/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package object.oriented.basics;

/**
 *
 * @author Aluno
 */
public class ObjectOrientedBasics {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Account c = new Account();
        
        c.balance = 1000;        
        c.name = "Joseph";
        c.accountId = 0001;
        
        c.deposit(200);
        c.withdrawal(300);
        c.deposit(500);
        c.withdrawal(250);

        System.out.println(c.balance);
    }
    
}
