import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class QuettaTeaHotel {

     
    static Queue<Order> orderQueue = new LinkedList<>();
    static int orderCounter = 1;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("☕ Welcome to Quetta Tea Hotel ☕");

        do {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Counter Login");
            System.out.println("2. Chef Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    counterMenu(sc); 
                    break;
                case 2:
                    chefMenu(sc);
                    break;
                case 3:
                    System.out.println("System Closed ☕");
                    break;
                default:
                    System.out.println("Invalid choice ❌");
            }
        } while (choice != 3);

        sc.close();
    }

    // COUNTER MENU
    static void counterMenu(Scanner sc) {
        int choice;

        do {
            System.out.println("\n--- COUNTER MENU ---");
            System.out.println("1. Add Order");
            System.out.println("2. Logout");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Customer Name: ");
                String name = sc.nextLine();

                System.out.print("Phone Number: ");
                String phone = sc.nextLine();

                System.out.print("Number of Tea Cups: ");
                int cups = sc.nextInt();

                Order o = new Order(orderCounter++, name, phone, cups);
                orderQueue.add(o); // Enqueue

                System.out.println("\nOrder Added Successfully ✔");
                System.out.println("Order ID: " + o.orderId);
                System.out.println("Total Bill: " + o.totalBill + " PKR");
            }

        } while (choice != 2); // Logout
    }

    // CHEF MENU
    static void chefMenu(Scanner sc) {
        int choice;

        do {
            System.out.println("\n--- CHEF MENU ---");
            System.out.println("1. Process Order");
            System.out.println("2. Logout");
            System.out.print("Choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                if (orderQueue.isEmpty()) {
                    System.out.println("No orders available ❌");
                } else {
                    Order o = orderQueue.poll(); // Dequeue

                    System.out.println("\nProcessing Order...");
                    System.out.println("Order ID: " + o.orderId);
                    System.out.println("Customer: " + o.name);
                    System.out.println("Tea Cups: " + o.cups);
                    System.out.println("Bill: " + o.totalBill + " PKR");
                    System.out.println("Order Completed ✔");
                }
            }

        } while (choice != 2); // Logout
    }
}