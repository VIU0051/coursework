/*
 * The Product.java class
 * This is used to store data of one product, the ProductList class uses this in order to be able to do the functionalities that we need and it 
 * also stores the activities specifically the last 4 activities of the product
 */

package com.mycompany.artefact;
import java.util.ArrayList;


public class Product extends Main {
    private int product_id;
    private String product_name;
    private String product_entry_date;
    private int product_quantity;
    ArrayList<Activity> activityList = new ArrayList<Activity>();
    private int addActivity;
    private String activity_date;

    // This is the constructor of the Product class where all the variables are intialised, along with some variables assigned to values
    public Product(int product_id, String product_name, String product_entry_date, int product_quantity) {
        this.product_id = product_id;
        this.product_name = product_name;
        this.product_entry_date = product_entry_date;
        this.product_quantity = product_quantity;
        addActivity = 1;
        activity_date = "12/12/2025";
    }

    // This is used to get the product id of a product, this method is used to check whether the Product ID is in the Linked List from a product id that the user has inputted.
    public int getProductID() {
        return product_id;
    }

    // This is where the ArrayList implementation is used from the Java Collection Framework
    
    // This method is used to add stock to a product, it does this by getting an input from the user of the amount they want to add
    public void AddToStock(int add_quantity_amount) {
        // This if statement is used to check when the user inputs negative stock amounts and when they do it prints a message to them
        if (add_quantity_amount <= 0) {
            System.out.println("You can not add invalid stock amounts!");
            return;
        }
        else {
            // This variable is assigned to add the quantity of the product given the input from the user
            product_quantity = product_quantity + add_quantity_amount;

            // This creates a new instance of Activity (being newActivity) and the parameters for Activity are assigned it's values from this
            Activity newActivity = new Activity(addActivity, "Add Stock", add_quantity_amount, activity_date);
            // This will increment the addActivity (being the activity_id) by 1
            addActivity = addActivity + 1;

            // This checks if there is 4 activities that already exist in the arraylist for that product, if there are then it will remove first index of the list to continue to store 4 activities
            if (activityList.size() == 4) {
            activityList.remove(0);
            }
            
            // This will add the Activity that we have just done into the activity list of that product
            activityList.add(newActivity);
        }
    }

    // This method is used to remove stock from a product, as with adding stock it gets an input from the user of the amount they want to remove
    public void RemoveFromStock(int remove_quantity_amount) {
        // This if-elif statement checks when the user inputs a negative stock amount and it also checks if what the user has entered exceeds the product's quantity
        if (remove_quantity_amount <= 0) {
            return;
        }
        else if (remove_quantity_amount > product_quantity) {
            System.out.println("You cannot remove the exceeded stock that is available");
            return;
        }
        else {
            // This variable is assigned to remove the quantity of the product given the input from the user
            product_quantity = product_quantity - remove_quantity_amount;
            // This creates a new instance of Activity (being newActivity) and the parameters for Activity are assigned it's values from this
            Activity newActivity = new Activity(addActivity, "Remove Stock", remove_quantity_amount, activity_date);
            // This will increment the addActivity (being the activity_id) by 1
            addActivity = addActivity + 1;

            // This checks if there is 4 activities that already exist in the arraylist for that product, if there are then it will remove first index of the list to continue to store 4 activities
            if (activityList.size() == 4) {
            activityList.remove(0);
            }

            // This will add the Activity that we have just done into the activity list of that product
            activityList.add(newActivity);
        }
    }

    // This method is used to display the last 4 activities of a given product, this is our own implementation of Insertion Sort
    public void displayLastFourActivitiesSort() {

        // If there are no activities for that product, it will a print a message telling the user that there are no activities for that product
        if (activityList.size() == 0) {
            System.out.println("No activities in this product");
        }

        // This for loop starts from the second element until the end of the ArrayList
        for (int i = 1; i < activityList.size(); i++) {
            // This is used to keep the activity in the correct posistion
            Activity activityKey = activityList.get(i);
            // This variable is used to get the Activity Quantity of the Product using the Activity class
            int quantityKey = activityKey.getActivityQuantity();
            // This sets the inner loop index, which will be used to sort the Activity List in order
            int j = i - 1;
            // This will loop through just before the start of the list and also checks if the position is greater then the quantity
            while (j >= 0 && activityList.get(j).getActivityQuantity() > quantityKey) {
                // This uses the .set() method from ArrayList data structure, to shift the index of j to the right, shifting big elements to the right
                activityList.set(j + 1, activityList.get(j)); 
                // This variable is then used to shift to the left, and it is iterated until the correct position of the activity quantity is found
                j = j - 1;
            }
            // This will then insert the activity into the correct position to show that the sorting has been done
            activityList.set(j + 1, activityKey);
        }
        
        // This will then print the activity list of the specified product
        System.out.println(activityList);
    }
    
    // This method is used to convert the Product object into actual readable output, without this it will show the memory of where it is stored
    public String toString()
    {
        return "ID: " + product_id + ", Name: " + product_name + ", Date: " + product_entry_date + ", Quantity: " + product_quantity + "\n";
    }
}
