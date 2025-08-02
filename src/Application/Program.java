package Application;

import Model.Entities.Account;
import Model.Entities.Exception.DomainException;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main (String [] args){


        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        try {

            System.out.println("Enter account data");
            System.out.print("Number: ");
            int number = sc.nextInt();
            sc.nextLine();
            System.out.print("Holder: ");
            String holder = sc.nextLine();
            System.out.print("Initial balance: ");
            Double balance = sc.nextDouble();
            System.out.print("WithDraw limit: ");
            Double withdraw = sc.nextDouble();

            Account conta = new Account(number, holder, balance, withdraw);

            System.out.println("Your Balance " + conta.getBalance());

            System.out.print("Enter amount for withdraw: ");
            Double amount = sc.nextDouble();

            conta.withdraw(amount);

            System.out.println(conta);
            sc.close();
        }
        catch (DomainException e){
            System.out.println("Withdraw Error " + e.getMessage());
        }
        catch(RuntimeException e){
            System.out.println("Unexpected Error");
        }
    }
}
