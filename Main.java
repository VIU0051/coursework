/*
 * The Main.java class
 * This is used to store the menu that the user will be using in order to, add, display, delete, update product stock and also seeing the activity of the product
 * it is used to keep the application flowing and uses our Product lIst class to 
 */

package com.mycompany.artefact;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    // This stores an instance of ProductList which our implementation of Linked List to manage and handle the products
    private static ProductList productList = new ProductList();
    
    public static void main(String[] args) {
        supermarket_menu();
    }       
    
    // This method is used to run the supermarket menu and the options use the productList instance
    public static void supermarket_menu() {
        Scanner input = new Scanner(System.in);
        System.out.print("Supermarket Menu: \n\n 1. Add Product \n 2. Display Existing Products \n 3. Delete Product \n 4. Update Product Quantity \n 5. Display Product Activity \n 6. Exit Menu \n\n");
        System.out.print("Which option do you want to select? ");
        // This try and catch statement is used to make sure that the program doesn't have an error and allows the program to continue, keeping flow consistent.
        try {
            int menu = input.nextInt();
            input.nextLine();

            if (menu == 1) {
                createNewProduct();
            }
            else if (menu == 2) {
                displayProductList();
            }
            else if (menu == 3) {
                deleteProduct();
            }
            else if (menu == 4) {
                updateProductQuantity();
            }
            else if (menu == 5) {
                displayProductActivity();
            }
            else if (menu == 6) {
                System.out.println("Exiting Supermarket Menu");
                System.exit(0);
            }
        } catch (InputMismatchException exception) {
            System.out.println("Please make sure your entering integer value when making your choice! \n\n");
            supermarket_menu();
        }
    }
    
    // This method is used to add the product into our Linked List, it asks the user of the ID, Name, Date and Quantity of the Product then adds it to the Linked List
    public static void createNewProduct() {
        Scanner input = new Scanner(System.in);

        try {
            System.out.println();
            System.out.println("Enter the product ID (integer value): ");
            int product_id = input.nextInt();
            input.nextLine();
        
            System.out.println("Enter the product name (string): ");
            String product_name = input.nextLine();
        
            System.out.println("Enter the product entry date (string): ");
            String product_entry_date = input.nextLine();
        
            System.out.println("Enter the quantity of the product (integer value): ");
            int product_quanity = input.nextInt();
            
            // This creates a new instance of Product in which the variables the user inputted is stored in the Product's constructor
            Product newProduct = new Product(product_id, product_name, product_entry_date, product_quanity);
        
            // This uses the addProduct() from our ProductList (LinkedList) implementation in order to add the product to the productList
            productList.addProduct(newProduct);
            System.out.println();
            System.out.print("The Product has been successfully added to the system! \n\n");
        
            supermarket_menu();
        }

        catch (InputMismatchException exception) {
            System.out.println("Make sure you enter valid values for each of the fields.");
            createNewProduct();
        }
    }
    
    // This method displays the products that are in the system of the supermarket
    public static void displayProductList() {
        Scanner input = new Scanner(System.in);
        System.out.println();
        System.out.print("Products: \n");
        // This uses the .displayProducts method from the ProductList in order to display the products which have been added
        productList.displayProducts();
        System.out.println();
        // This will tell the user whether they want to go back to the menu
        System.out.print("Do you want to go back to the menu? (Y or N): ");
        String choice = input.nextLine();
        if (choice.equalsIgnoreCase("Y"))
        {
            supermarket_menu();
        } 
        else if (choice.equalsIgnoreCase("N"))
        {
            System.exit(0);
        }
    }
    
    // This method is used to delete a product from the ProductList given a Product ID from user input
    public static void deleteProduct() {
        Scanner input = new Scanner(System.in);
        System.out.println();
        System.out.println("What is the product that you want to delete (Give Product ID): ");
        try {
            int id = input.nextInt();
            input.nextLine();
            // This variable is assigned to a method that we have implemented in the LinkedList being linear search using the user input
            int position = productList.productListSearch(id);
            // This if-else statement checks if the product ID exists, if it doesn't then a message will print and if it does it will go through with deleting the product in the position of the list
            if (position == -1) {
                System.out.println("Product ID: " + id + " was not found \n");
            }
            else {
                // This uses the deleteProdctFromProductList() method from the ProductList class which is used to delete the Product given it's position in the Linked List
                productList.deleteProductFromProductList(position);
                System.out.println();
                System.out.println("The product has been deleted from our system \n");
            }
        
            supermarket_menu();

        } catch (InputMismatchException exception) {
            System.out.println("Make sure that you enter a integer value for the product ID.");
            deleteProduct();
        }
    }

    // This method is used to update the stock of a product, from either adding or removing the product quantity
    public static void updateProductQuantity() {
        Scanner input = new Scanner(System.in);
        System.out.print("\n");
        System.out.println("What product do you want to update the stock on? (Give Product ID): ");
        try {
            int id = input.nextInt();
            input.nextLine();
            System.out.println();
            // This variable is assigned to a method that we have implemented in the Linked List being linear search using the user input
            int position = productList.productListSearch(id);
            // This if-else statement checks if the product ID exists, if it doesn't it will send a message, if it does then it will get the details of the Product and use that to do either two processes of adding or removing stock
            if (position == -1) {
                System.out.println("Product ID: " + id + " was not found");
                supermarket_menu();
            }
            else {
                // This variable being product is assigned to a method in the ProductList class which gets all the details of the product that the user entered as input
                Product product = productList.getProductNode(position);
                System.out.println("Do you want to add stock to product or remove stock to product (+ or -): ");
                String stock_choice = input.nextLine();
                    if (stock_choice.equals("+")) {
                        System.out.println("How much stock are you adding to the Product? ");
                        int added_product_quantity = input.nextInt();
                        input.nextLine();
                        // This if statement will check if the user entered a negative value, if they have then it will print a message then telling the user to try again.
                        if (added_product_quantity <= 0) {
                            System.out.println("You cannot remove invalid stock amounts, please try again");
                            int valid_added_quantity = input.nextInt();
                            input.nextLine();
                            added_product_quantity = valid_added_quantity;
                        }
                        // This uses the AddToStock method from the Product class in order to increase product quantity given input from the user
                        product.AddToStock(added_product_quantity);
                        System.out.println();
                        System.out.println("You have successfully added the product's stock \n");

                    }
                    else if (stock_choice.equals("-")) {
                        System.out.println("How much stock are you removing from the Product? ");
                        int removed_product_quantity = input.nextInt();
                        input.nextLine();
                        // This will check if the user entered a negative value, if they have then it will print a message, telling the user to try again.
                        if (removed_product_quantity <= 0) {
                            System.out.println("You cannot remove negative stock amounts, please try again: ");
                            int valid_removed_quantity = input.nextInt();
                            input.nextLine();
                            removed_product_quantity = valid_removed_quantity;
                        }
                        // It will also check if the removed product quantity amount is more then the quantity that the product has, if it does then it will print a message telling the user to try again
                        else if (removed_product_quantity > product.getProductID()) {
                            System.out.println("You cannot remove exceeded stock that already exists of that product. Please try again: ");
                            int valid_quantity = input.nextInt();
                            input.nextLine();
                            removed_product_quantity = valid_quantity;
                        }
                        // This uses the RemoveFromStock method from the Product class in order to decrease product quantity given input from the user
                        product.RemoveFromStock(removed_product_quantity);
                        System.out.println();
                        System.out.println("You have successfully removed the product's stock \n");
                    }
                    else {
                        System.out.println("Invalid option. Please try again. \n\n");
                        // This will call the method itself in order to give a user a chance to enter the correct option
                        updateProductQuantity();
                    }
                    // This will tell the user whether they want to continue updating the product stock or updating a different product's stock
                    System.out.println("Do you want to continue updating the product stock/updating a different product stock (Y or N)? ");
                    String user_choice = input.nextLine();
                    if (user_choice.equalsIgnoreCase("Y")) {
                        updateProductQuantity();
                    }
                    else if (user_choice.equalsIgnoreCase("N")) {
                        supermarket_menu();
                    }
            }
        } catch (InputMismatchException exception) {
            System.out.println("Enter a integer value for the Product ID and also for when your adding and removing stock from a product!");
            updateProductQuantity();
        }
    }

    // This method is used to display the activity of a product, activities being Add Stock and Remove Stock using the method above. It shows the last 4 activites sorted by activity quantity.
    public static void displayProductActivity() {
        Scanner input = new Scanner(System.in);
        System.out.println("What is the product that you want to see the activities for? (Give Product ID): ");
        try {
            int id = input.nextInt();
            input.nextLine();
            // This variable is assigned to a method that we have implemented in the LinkedList being linear search using the user input
            int position = productList.productListSearch(id);

            if (position == -1) {
                System.out.println("No activity for that product. ");
                supermarket_menu();
            }
            // This variable being product is assigned to a method in the ProductList class which gets all the details of the product that the user put
            Product product = productList.getProductNode(position);
            System.out.println("This is the last 4 activities of Product ID " + id + ": ");
            // This uses the displayLastFourActivitiesSort method from the Product class in order to display the last 4 activites sorted by the activity quantity (being number of stock added or removed)
            product.displayLastFourActivitiesSort();
            System.out.println();

            supermarket_menu();
        } catch (InputMismatchException exception) {
            System.out.println("Make sure to enter an integer value for the Product ID");
            displayProductActivity();
        }
    }
}
    

