import java.util.*;

public class Report{
public static void main(String[]args){
   Scanner scan = new Scanner(System.in);
   // Taking input as report card marks and student name 
   System.out.println("student Name");
   String name = scan.nextLine();
  System.out.println("Science marks");
  int science = scan.nextInt();
    System.out.println("Maths marks");
    int maths = scan.nextInt();
    System.out.println("English marks");
    int english = scan.nextInt();
    int sum = science + maths + english;
    System.out.println("Total marks is" + sum);
    // Calculating percentage
    float percentage = (sum / 300.0f) * 100;
    System.out.println("Percentage is" + percentage);
    
}
}