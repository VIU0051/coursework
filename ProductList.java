/*
* The ProductList.java was our implemntation of the Linked List Data Structure
* This is used to store our product list and to allow us do our functionalities that were required like adding, 
* displaying and also deleting a product of the linked list
*/

package com.mycompany.artefact;

public class ProductList {
    // This variable has the type Node and this is the head of the Linked List
    private Node head;
    
    // This is the constructor of the ProductList class in which it will intialise the head to null as the Linked List will first be empty
    public ProductList() {
        // The head node is on the top of the Linked List and it intialises it with assigning it to null as at first the list is empty
        head = null;
    }
    
    // This method is used to add the product to the product list
    public void insert(Product product)
    {
        // This variable is assigned to a new instance of the Node which will contain the product
        Node new_node = new Node(product);
        // This is a reference to the next node of the Linked List, as the next node of the list will be empty
        new_node.next = null;
        
        // This if-else statement checks whether the linked list is empty, this checks if the head does not contain anything
        if (head == null) {
            // This creates a new node in the head of the list
            head = new_node;
        }
        else {
            Node last = head;
            // This will loop through the Linked List until the last node
            while (last.next != null) {
                // This will put the pointer into the next node
                last = last.next;
            }
            // This variable will add the new node to the last node of the LinkedList
            last.next = new_node;
        }
    }
    
    // This method is just used to make it neat and nicely foramtted when writing the code in the main function
    public void addProduct(Product product)
    {
        // This calls the insert function from above and gets the product that the user will add
        insert(product);
    }
    
    // This method will display the products that are in the Linked List
    public void displayProducts()
    {
        // It starts with the current node being at the head (or top) of the LinkedList
        Node currentNode = head;

        // This checks whether the Linked List has nothing in it by checking the head of the Linked List
        if (currentNode == null) {
            System.out.println("No products found.");
            return;
        }
        
        // This will loop through the entire Linked List checking each Node to see if it has data in them until the next Node has nothing left
        while (currentNode != null) {
            // This will print out the data that the Node has being our Product, which is assigned to our data variable as in our Node class
            System.out.print(currentNode.data);
            // This will then go to the next node to check if there is any more data in the nodes
            currentNode = currentNode.next;
        }

    }
    
    // This method is our own Linear Search implementation that we added, in which it get's the product id that the user entered and searches through the Linked List to see if it exists
    public int productListSearch(int product_id) {
        // It starts with the current node being at the head (or top) of the LinkedList
        Node currentNode = head;
        // We then intialise a variable being position, which is the manual index of each of the Nodes in our product
        int position = 0;
        // This will loop through the entire Linked List checking each Node to see if it has data in them until the next Node has nothing left
        while (currentNode != null) {
            // This if statement will check that if the Product ID matches with the product_id that the user has entered and wants to find
            if (currentNode.data.getProductID() == product_id) {
                // This will then return the position of the Node of where that product is in the Linked List
                return position;
            }
            // This is used incase the product that the person is looking for is at the start of the node, this will go the next Node of the Linked List
            currentNode = currentNode.next;
            // This will increment the position for each node, so that it finds the correct Node which contains the product that the user wants to find
            position++;
        }
        return -1;
    }

    // This method is used to just get the specific Product that is contained in the Node by getting the input of the position which is assigned when the user input's the user ID
    public Product getProductNode(int position) {
        // This if statement is just used to check that a position cannot be negative for when you get the position
        if (position < 0) {
            return null;
        }
        
        // It starts with the current node being at the head (or top) of the LinkedList
        Node currentNode = head;
        // We intialise a index variable which is assigned to 0, as Linked List do not contain indexes, as they are not stored continously in memory but more spread out
        int index = 0;
        
        // This will loop through the entire Linked List checking each Node to see if it has data in them until the next Node has nothing left
        while (currentNode != null) {
            // This if statement checks whether the index is the same as the position that the user inputted in from the product id
            if (index == position) {
                // When it does, it will then return the Product that is specified from the User
                return currentNode.data;
            }
            // This is used incase the product that the person is looking for is at the start of the node, this will go the next Node of the Linked List
            currentNode = currentNode.next;
            // This will index the position for each node, so that it finds the correct Node which contains the product that the user wants to find
            index++;
        }
        return null;
    }
    
    // This method is used to delete a product from the Linked List, given it's position that is inputted from the user of the product id that they are looking for
    public void deleteProductFromProductList(int position) {
        // This if-else-if statement is used to check that the product id that the user inputted in exists
        if (position < 0) {
            return;
        }
        // This will check if there is data at the head of the Linked List, if there is then it will delete the first element from the Linked List
        else if (position == 0) {
            // This variable is assigned to remove the first node, by moving the head to the next node
            head = head.next;
            return;
        }
        // This variable is used as the pointer to show where the current node will start at being the head.
        Node currentNode = head;
        // We intialise a index variable which is assigned to 0, as Linked List do not contain indexes, as they are not stored continously in memory but more spread out
        int index = 0;
        
        // This will loop thorugh the Linked List until it stops at the node before the one that you want to delete
        while (currentNode != null && index < position - 1) {
            currentNode = currentNode.next;
            index = index + 1;
        }

        // This if statement will just check if either the current node being the head or the next node after the head is empty, this will then display a message
        if (currentNode == null || currentNode.next == null) {
            System.out.println("You have entered a ID that does not exist");
            return;
        }

        // This variable is assigned in order to be used to delete the Node, that the user has selected, once deleted it will make the links with other existing nodes so that you cannot retrieve it anymore
        currentNode.next = currentNode.next.next;
    }
}
