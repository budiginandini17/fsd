import java.util.Scanner;
public class Atm{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int balance=5000;
        System.out.print(" enter the name");
        String name =sc.nextLine();
        System.out.print(" enter account number");
        int acc=sc.nextInt();
        System.out.print(" enter the deposit amount ");
        balance+=sc.nextInt();
        System.out.print(" enter the withdrawn amount");
        int am=sc.nextInt();
        if(am<=balance)
            balance-=am;
        else
           System.out.println(" in sufficent amount");
        System.out.println("name"+name);
        System.out.println("account num"+acc);
        System.out.println("balance "+ balance);
    }
}