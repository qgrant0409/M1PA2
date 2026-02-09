import java.util.Scanner ; 
public class question4 {
    public static void main(String[] args) {
     
    Scanner scnr = new Scanner(System.in);
    
    System.out.println("Please Enter the Amount of Cars Bought");
    int carsbought = scnr.nextInt();
    int luxcar = 0 ;
    double totalprice = 0;

    for(int i=1 ; i<= carsbought; i++) {
    System.out.println("Please Enter the price of your car:");
    double carprice = scnr.nextDouble() ;

    totalprice += carprice ;
    
        if(carprice<150000) {
            System.out.println("Your car is " + carprice + " therefore, it is not a luxury car.") ;
                    carprice =+ totalprice ;
              }
            else {
                System.out.println("Your car is " + carprice + " therefore, it is a luxury car.") ;
                luxcar++ ; } }

                System.out.println("There are " + luxcar + " total luxury cars") ;
                System.out.print("There was ");
                System.out.printf("%.2f", totalprice);
                System.out.print("$ total spent on these cars");
                
                scnr.close();
            }
    
    }

