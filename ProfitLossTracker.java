import java.util.List;
import java.util.Scanner;

public class ProfitLossTracker {
public static void main(String[]args){
Scanner sc = new Scanner(System.in);

    // input for consumer products and quantity

    System.out.println("Enter the name of the product: ");
    String name = sc.nextLine();

    System.out.println("Enter the contact number: ");
    long contact = sc.nextLong();

    System.out.println("Enter the quantity: ");
    int quantity = sc.nextInt();

    // input for cost price and selling price

System.out.println("Enter the cost price: ");
    double costPrice = sc.nextDouble();

    System.out.println("Enter the selling price: ");
    double sellingPrice = sc.nextDouble();

    // calculate profit or loss

System.out.println("Calculating profit or loss...");
    double totalCost = costPrice * quantity;
System.out.println("Total Cost: " + totalCost);
    double totalSelling = sellingPrice * quantity;
System.out.println("Total Selling: " + totalSelling);
    double profitOrLoss = totalSelling - totalCost;
    // Then final profit loss price 
    System.out.println("Name: " + name);
    System.out.println("Contact: " + contact);
    System.out.println("Quantity: " + quantity);
    System.out.println("Cost Price: " + costPrice);
    System.out.println("Selling Price: " + sellingPrice);
    System.out.println("Profit/Loss: " + profitOrLoss);


}
}
