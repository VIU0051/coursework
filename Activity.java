/*
 * The Activity.java class
 * This is used to store an activity of an product, which for this is adding and removing from stock of a product and is used in the Product class
 */


package com.mycompany.artefact;

public class Activity extends Main {
    private int activity_id;
    private String activity_name;
    private int activity_quantity;
    private String activity_date;
    
    // This is the constructor of the Activity class, which is just used to intialise the variables to itself and is also used to assign variables from the functionalities
    public Activity(int activity_id, String activity_name, int activity_quantity, String activity_date) {
        this.activity_id = activity_id;
        this.activity_name = activity_name;
        this.activity_quantity = activity_quantity;
        this.activity_date = activity_date;
    }
    
    // This getter method just returns the activity quantity, being the quantity that the user added or removed for example
    public int getActivityQuantity() {
        return activity_quantity;
    }
    
    // This method is used to convert the activity object into actual readable output, without this it will show the memory of where it is stored
    public String toString()
    {
        return "ID: " + activity_id + ", Name: " + activity_name + ", Quantity: " + activity_quantity + ", Date: " + activity_date + "\n";
    }

    
}
    

