import java.util.Scanner ; 

public class question1 {
    public static void main(String[] args) {
    
Scanner scnr = new Scanner(System.in) ; 

System.out.println("Please enter how much money you have in your budget");
System.out.println("Ipads are 299.99$");
double budget = scnr.nextDouble() ; 
double ipadcost = 299.99 ;


int amount = (int) (budget/ipadcost) ;
double leftover = budget - (amount*ipadcost) ; 

System.out.println("You can buy " + amount + " Ipads with your budget");
System.out.print("You have ");
System.out.printf("%.2f" , leftover) ; 
System.out.print("$ leftover") ; 



scnr.close();

    }
}
