/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a1_q1;

/**
 *
 * @author root
 */

public class rectangle extends shape{
    private int length, width;
    
    public rectangle(String color, int length, int width) {
        super(color);
        this.length = length;
        this.width = width;
    }
    
    @Override
    public double getArea(){
        return length * width;
    }
    
    @Override
    public String toString() {
        return "rectangle[length=" + length + ",width=" + width + "," + super.toString() + "]";
    }
    
    // specific method for Rectangle only
    public void displayRectangle() {
        System.out.println("This is a rectangle-specific method.");
    }
}
