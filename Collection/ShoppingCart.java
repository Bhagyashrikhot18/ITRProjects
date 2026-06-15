package Collection;

import java.util.ArrayList;
import java.util.Scanner;

class Product {
    String name;
    int qty;

    Product(String name, int quantity) {
        this.name = name;
        this.qty = quantity;
    }

    public String toString() {
        return "Product: " + name + ", Quantity: " + qty;
    }
}

 class ShoppingCart {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Product> cart = new ArrayList<>();

        int ch;

        do {
            System.out.println("\n~~~~~~~~ ONLINE SHOPPING CART ~~~~~~~~");
            System.out.println("1. Add Product");
            System.out.println("2. View Cart");
            System.out.println("3. Update Product");
            System.out.println("4. Remove Product");
            System.out.println("5. Display Final Cart");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            ch = sc.nextInt();
            sc.nextLine();

            switch (ch) {

                case 1:
                    System.out.println("Enter a Product Name:");
                    String name = sc.nextLine();

                    System.out.println("Enter Quantity:");
                    int qty = sc.nextInt();

                    cart.add(new Product(name, qty));
                    System.out.println("Product added successfully.");


                     break;
                case 2:
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty.");
                    } else {
                        System.out.println("\nCart Items:");
                        for (int i = 0; i < cart.size(); i++) {
                            System.out.println((i + 1) + ". " + cart.get(i));

                        }
                    }
                    break;


                case 3:
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty.");
                        break;
                    }

                    System.out.print("Enter product number to update: ");
                    int updateIndex = sc.nextInt() - 1;
                    sc.nextLine();

                    if (updateIndex >= 0 && updateIndex < cart.size()) {
                        System.out.print("Enter new product name: ");
                        cart.get(updateIndex).name = sc.nextLine();

                        System.out.print("Enter new quantity: ");
                        cart.get(updateIndex).qty = sc.nextInt();

                        System.out.println("Product updated successfully.");
                    } else {
                        System.out.println("Invalid product number.");
                    }
                    break;

                case 4:
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty.");
                        break;
                    }

                    System.out.print("Enter product number to remove: ");
                    int removeIndex = sc.nextInt() - 1;

                    if (removeIndex >= 0 && removeIndex < cart.size()) {
                        cart.remove(removeIndex);
                        System.out.println("Product removed successfully.");
                    } else {
                        System.out.println("Invalid product number.");
                    }
                    break;

                case 5:
                    System.out.println("\n~~~~~~~ FINAL CART ~~~~~~~~");
                    if (cart.isEmpty()) {
                        System.out.println("Cart is empty.");
                    } else {
                        for (Product p : cart) {
                            System.out.println(p);
                        }
                    }
                    break;

                case 6:
                    System.out.println("Thank you for shopping!");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (ch != 6);

        sc.close();
    }
}