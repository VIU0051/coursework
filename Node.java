/*
* Node.java
* This is used by ProductList class as with Linked Lists they usually have Nodes, this class is used to create the Nodes in the Linked List
*/

package com.mycompany.artefact;

public class Node {
    // This is a Node that will contain the data of the Product
    Product data;
    // This is a reference to the next Node as the Product Node will contain a reference to the next node, to show the links between each Node
    Node next;
    
    // This is the constructor of the Node class and is used for creating a Node in the Linked List
    public Node(Product product)
    {
        // This variable is assigned to the data of the product and is used throughout the application, in order to get the details of the product
        data = product;
        // This variable is assigned to null, as with the creation there will be no other Nodes as of yet
        next = null;
    }
}
