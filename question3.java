import java.util.Scanner ; 
public class question3 {
    public static void main(String[] args) {
    
    Scanner scnr = new Scanner(System.in); 
    double croco = 29.99 ; 
    double crocp = 39.99 ; 


    System.out.println("Please Enter How Many Crocs Were Bought:");
    int bought = scnr.nextInt();
    double spent = (bought*croco) ; 

    System.out.println("Please Enter How Many Crocs Were Sold:") ; 
    int sold = scnr.nextInt(); 
    double made = (sold*crocp) ; 

    double employeecomm = (.15*made) ; 

    System.out.print ("The store spent " );
    System.out.printf("%.2f", spent);
    System.out.println("$ purchasing items. ") ; 

    System.out.print("The store made " );
    System.out.printf("%.2f", made);
    System.out.println("$ selling items. ") ; 

    System.out.print("The employees made " );
    System.out.printf("%.2f", employeecomm);
    System.out.println("$ from being paid their commission. ") ; 

    Double totalcomm = (made - spent - employeecomm) ;
        if (totalcomm > 0){
            System.out.print ("The company made ");
            System.out.printf ("%.2f" , totalcomm) ; 
            System.out.print("$ in revenue");
        }
        else {
            System.out.print ("The company lost ");
            System.out.printf ("%.2f" , totalcomm) ; 
            System.out.print("$ in revenue");
        }

    scnr.close();


    

        
    }
}
