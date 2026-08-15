import java.util.Scanner;

public class Billingsystem {
    public static void main(String[]args){
Scanner scan = new Scanner(System.in);

// Taking input as number of items and total amount

System.out.println("Enter number of items");
int items = scan.nextInt();
System.out.println("Enter total amount");
double totalAmount = scan.nextDouble();

// Calculating average amount including tax

double tax = totalAmount * 0.18; // Assuming 18% tax
double averageAmount = (totalAmount + tax) / items;
scan.nextLine(); // Consume the newline character left by nextDouble()

System.out.println("Enter the name of the customer");
String customerName = scan.nextLine();
System.out.println("Customers contact number");
long contactNumber = scan.nextLong();
scan.nextLine(); // Consume the newline character left by nextLong()


System.out.println("Customer Name: " + customerName);
System.out.println("Contact Number: " + contactNumber);
System.out.println("Enter total items purchased: " + items);
System.out.println("Enter the total Amount: " + totalAmount);
System.out.println("Tax amount: " + tax);
System.out.println("Average amount including tax: " + averageAmount);


scan.close();



    }

}

  

    