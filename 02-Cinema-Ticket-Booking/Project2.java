// Mini Project 2: Cinema Ticket Booking
//importing the library for taking input from the user
import java.util.Scanner;
//defining a class named Project2
public class Project2 {
    //entry point of the program
   public static void main(String[] args) {
   System.out.println("Welcome to the Cinema Ticket Booking System!");
  //creating an object of the scanner class to take the input from the user
   Scanner scanner = new Scanner (System.in);
   //variables: to store the number of customers served, total revenue and the next customer
   int customersServed = 0;
   double  totalRevenue = 0.0;
   char nextCustomer = 'y';
   //do...while loop to keep asking the user for the category and number of tickets until they choose not to serve the next customer
   do {
    System.out.print("Enter category (c for child, a for adult, s for senior): ");
    char category = scanner.next().charAt(0);  //taking the first character of the input string as the category
    System.out.println("Enter number of tickets:");
    int numTickets = scanner.nextInt(); //taking the input as an integer for the number of tickets
    double unitPrice = 0.0; //variable to store the unit price of the ticket based on the category
    switch (category) {
        case 'c':
            unitPrice = 5.0;
            break;
        case 'a':
            unitPrice = 9.0;
            break;
        case 's':
            unitPrice = 6.50;
            break;
        default:
            System.out.println("Error! Unknown category.");
            continue; // Skip to the next iteration of the loop
    }
    //checking if the number of tickets is less than 1  then displaying an error message and skipping to the next iteration of the loop
    if (numTickets < 1) {
        System.out.println("Error! Atlest one ticket.");
        continue; // skip the next iteration of the loop
    }
//checking if the number of tickets is greater than or equal to 4 then applying a 10% group discount and displaying a message
    if (numTickets >= 4) {
        unitPrice *= 0.9;  // applying a 10% discount
        System.out.println("Group discount applied (10%).");
    }


//calculating the total price and displaying it with two decimal places followed by EUR, incrementing the number of customers served and adding the total to the revenue
    
    double total = unitPrice * numTickets;
    System.out.println("Total: " + String.format("%.2f", total) + " EUR");
    //calculating the VAT at 20% and displaying it with two decimal places followed by EUR
    final double VAT = 0.20;
    double vatAmount = total * VAT;
    System.out.println("VAT: " + String.format("%.2f", vatAmount) + " EUR");
    customersServed++;  //incrementing the number of customers served 
    totalRevenue += total;  //adding the total to the revenue
//asking the user if they want to serve the next customer and taking the input as a character
    System.out.print("Next customer? (y/n): ");
    nextCustomer = scanner.next().charAt(0);
   } while (nextCustomer == 'y');
//displaying the total number of customers served and the totalrevenue and closing the scanner object
   System.out.println("Customers served: " + customersServed);
   System.out.println("Total revenue: " + String.format("%.2f", totalRevenue) + " EUR");
   
   scanner.close();
   }


}

