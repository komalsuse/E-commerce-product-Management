package com.ecommerce.db;

import java.util.Scanner;

public class MainDB {

    public static void main(String[] args) throws Exception {

        ProductServiceDB service = new ProductServiceDB();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== E-Commerce DB System =====");
            System.out.println("1. Add Product");
            System.out.println("2. Update Price");
            System.out.println("3. Delete Product");
            System.out.println("4. Search by Category");
            System.out.println("5. Top Selling");
            System.out.println("6. Order by Price");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Category: ");
                    String category = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Sales: ");
                    int sales = sc.nextInt();

                    service.addProduct(new Product(id, name, category, price, sales));
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int updateId = sc.nextInt();

                    System.out.print("Enter New Price: ");
                    double newPrice = sc.nextDouble();

                    service.updatePrice(updateId, newPrice);
                    break;

                case 3:
                    System.out.print("Enter ID to Delete: ");
                    int deleteId = sc.nextInt();
                    service.deleteProduct(deleteId);
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Enter Category: ");
                    String searchCategory = sc.nextLine();
                    service.searchByCategory(searchCategory);
                    break;

                case 5:
                    service.topSelling();
                    break;

                case 6:
                    service.orderByPrice();
                    break;

                case 7:
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}