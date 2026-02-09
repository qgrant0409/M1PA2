import java.util.Scanner ; 

public class question2 {
    public static void main (String[] args){
        Scanner scnr = new Scanner(System.in); 

        System.out.println("Please Enter the Current Number of Students Enrolled Thus Far");
        int currentstudents = scnr.nextInt();

        final int enrollment = 40 ; 
        int seatsleft = (enrollment - currentstudents) ; 

        if(currentstudents>= enrollment) {
            System.out.println("There is no more room to enroll your student. Try again next Semester!");
        } else {
            System.out.println("You may enroll your student(s). There are " + seatsleft + " seats left.") ; 
        }
        scnr.close();
        
    }
    
}

