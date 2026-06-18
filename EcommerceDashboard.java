import java.util.Scanner;

public class EcommerceDashboard {

    static String[] products = new String[100];
    static int[] prices = new int[100];
    static int count = 0;

    public static void addProduct(Scanner sc) {

        System.out.print("Enter Product Name: ");
        products[count] = sc.nextLine();

        System.out.print("Enter Product Price: ");
        prices[count] = sc.nextInt();

        count++;

        System.out.println("Product Added Successfully!");
    }

    public static void viewCart() {

        if (count == 0) {
            System.out.println("Cart is Empty!");
            return;
        }

        System.out.println("\n===== SHOPPING CART =====");

        for (int i = 0; i < count; i++) {
            System.out.println(
                    (i + 1) + ". " +
                    products[i] +
                    " - ₹" +
                    prices[i]);
        }
    }

    public static void removeProduct(Scanner sc) {

        if (count == 0) {
            System.out.println("Cart is Empty!");
            return;
        }

        System.out.print("Enter Product Name to Remove: ");
        String name = sc.next();

        int index = -1;

        for (int i = 0; i < count; i++) {

            if (products[i].equalsIgnoreCase(name)) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            System.out.println("Product Not Found!");
            return;
        }

        for (int i = index; i < count - 1; i++) {
            products[i] = products[i + 1];
            prices[i] = prices[i + 1];
        }

        count--;

        System.out.println("Product Removed Successfully!");
    }

    public static void generateBill() {

        if (count == 0) {
            System.out.println("Cart is Empty!");
            return;
        }

        int total = 0;
        int highest = prices[0];
        int lowest = prices[0];

        String costlyProduct = products[0];
        String cheapestProduct = products[0];

        System.out.println("\n===== BILL =====");

        for (int i = 0; i < count; i++) {

            System.out.println(
                    products[i] +
                    " - ₹" +
                    prices[i]);

            total += prices[i];

            if (prices[i] > highest) {
                highest = prices[i];
                costlyProduct = products[i];
            }

            if (prices[i] < lowest) {
                lowest = prices[i];
                cheapestProduct = products[i];
            }
        }

        double average = (double) total / count;

        System.out.println("\n===== SUMMARY =====");
        System.out.println("Total Products : " + count);
        System.out.println("Total Amount   : ₹" + total);
        System.out.println("Average Price  : ₹" + average);
        System.out.println("Costliest Item : " + costlyProduct +
                           " (₹" + highest + ")");
        System.out.println("Cheapest Item  : " + cheapestProduct +
                           " (₹" + lowest + ")");
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== E-COMMERCE DASHBOARD =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Cart");
            System.out.println("3. Remove Product");
            System.out.println("4. Generate Bill");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addProduct(sc);
                    break;

                case 2:
                    viewCart();
                    break;

                case 3:
                    removeProduct(sc);
                    break;

                case 4:
                    generateBill();
                    break;

                case 5:
                    System.out.println("Thank You For Shopping!");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}