
import java.util.Random;

/*
 * Bryce Beeskow
 * CSC 420 Data Structures & Algorithms
 * Session 4 Assignment 4 
 * 2/9/2026
 * Random List w/ Generics
 */
public class RandomList<E>{
    
    //doubly Linked node
    private class Node{
        E data;
        Node next;
        Node previous;
        
        Node(E data){
            this.data = data;
            next = null;
            previous = null;
        }
    }
    
    private Node head;
    private Node tail;
    private int size;
    private Random random = new Random();
    
    //Default Constructor
    public RandomList(){
        System.out.println("Submitted by: Bryce Beeskow - beeskowb@csp.edu");
        System.out.println("I certify that this is my own work.\n");
        size = 0;
    }
    
    //Optional Constructor
    public RandomList(E item) {
        this();
        randomAdd(item);
    }
    
    //Add item randomly
    public void randomAdd(E item) {
        int index = (size == 0) ? 0 : random.nextInt(size + 1);
        add(index, item);
    }
    
    //removing at random index
    public E randomRemove() {
        if (size == 0) {
            return null;
        }
        int index = random.nextInt(size);
        return remove(index);
    }
    
    //Get an item randomly
     public E randomGet() {
        if (size == 0) {
            return null;
        }
        int index = random.nextInt(size);
        return get(index);
    }
    
    //Print list forward
     public void printList() {
        System.out.println("Displaying List using element's default toString() method");
        Node current = head;
        int count = 1;
        while (current != null) {
            System.out.println(count + "> " + current.data);
            current = current.next;
            count++;
        }
    }
    
    //Print list in reverse
    public void printReverseList() {
        System.out.println("Displaying Reverse List using element's default toString() method");
        Node current = tail;
        int count = size;
        while (current != null) {
            System.out.println(count + "> " + current.data);
            current = current.previous;
            count--;
        }
    } 
     
    //Getting an element at a index
    public E get(int index) {
        Node node = getNode(index);
        return (node == null) ? null : node.data;
    }
 
    //Add at a specific index
   public void add(int index, E item) {
        if (index < 0 || index > size) {
            return;
        }

        Node newNode = new Node(item);

        if (size == 0) { // empty list
            head = tail = newNode;
        } else if (index == 0) { // add at head
            newNode.next = head;
            head.previous = newNode;
            head = newNode;
        } else if (index == size) { // add at tail
            tail.next = newNode;
            newNode.previous = tail;
            tail = newNode;
        } else { // add in middle
            Node current = getNode(index);
            newNode.previous = current.previous;
            newNode.next = current;
            current.previous.next = newNode;
            current.previous = newNode;
        }
        size++;
    }
    
    //Removing at a specific index
    public E remove(int index) {
        if (index < 0 || index >= size) {
            return null;
        }

        Node removed;

        if (size == 1) {
            removed = head;
            head = tail = null;
        } else if (index == 0) {
            removed = head;
            head = head.next;
            head.previous = null;
        } else if (index == size - 1) {
            removed = tail;
            tail = tail.previous;
            tail.next = null;
        } else {
            removed = getNode(index);
            removed.previous.next = removed.next;
            removed.next.previous = removed.previous;
        }

        size--;
        return removed.data;
    }
    
    // Getting node at a index
    private Node getNode(int index) {
        if (index < 0 || index >= size) return null;

        Node current; 

        // Optimize traversal
        if (index < size / 2) {
            current = head;
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.previous;
            }
        }
        return current;
    }
    
    //Size accessor
    public int size() {
        return size;
    }
    
    public static void main(String[] args) {
        System.out.println("New RandomList with Strings");
        RandomList<String> list = new RandomList<>();

        String[] words = {
            "One", "Two", "Three", "Four", "Five",
            "Six", "Seven", "Eight", "Nine", "Ten"
        };

        for (String s : words) {
            list.randomAdd(s);
        }

        list.printList();
        list.printReverseList();

        System.out.println("Removed Element: " + list.randomRemove());
        list.printList();

        list.randomAdd("Eleven");
        list.printList();

        System.out.println("Random Element: " + list.randomGet());
        System.out.println("Specific Element: " + list.get(0));
        System.out.println("Specific Element: " + list.get(list.size() - 1));
        System.out.println("Specific Element: " + list.get(20));
        System.out.println("Specific Element: " + list.get(3));
        System.out.println("Specific Element: " + list.get(-1));

        System.out.println("\nNew RandomList with Integers");
        RandomList<Integer> intList = new RandomList<>();

        for (int i = 1; i <= 10; i++) {
            intList.randomAdd(i);
        }

        intList.printList();

        System.out.println("Removed Item: " + intList.randomRemove());
        System.out.println("Removed Item: " + intList.randomRemove());

        System.out.println("List after Removals");
        intList.printList();

        System.out.println("Random Item is: " + intList.randomGet());
    }
}
