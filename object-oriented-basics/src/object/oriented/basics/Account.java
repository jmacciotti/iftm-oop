package object.oriented.basics;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Aluno
 */
public class Account {

    double balance;
    String name;
    int accountId;
    
    void deposit(double value) {
        this.balance += value;
    }
    
    boolean withdrawal(double value) {
        if (value > this.balance) {
            System.out.println("Insuficient Balance");
            return false;
        } else {
            this.balance -= value;
            System.out.println("Succesfull Withdrawal");
            return true;
        }
    }    
}
