/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package a1_q1;

/**
 *
 * @author root
 */
public class A1_Q1 {
    public static void main(String[] args) {
        // Upcasting: Treating a Rectangle as a Shape
        shape s1 = new rectangle("Red", 4, 5);
        shape s2 = new triangle("Blue", 4, 6);
        
        // 2. Polymorphism: getArea() calls the subclass implementation
        System.out.println(s1.toString() + " Area: " + s1.getArea());
        System.out.println(s2.toString() + " Area: " + s2.getArea());
        
        // 3. Downcasting: Converting a Shape back to its specific type
        if (s1 instanceof rectangle) {
            rectangle rect = (rectangle) s1; // Explicit downcast
            rect.displayRectangle();
        }
        
    }
    
}
