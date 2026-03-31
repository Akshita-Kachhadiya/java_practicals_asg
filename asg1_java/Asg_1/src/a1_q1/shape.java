/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a1_q1;

/**
 *
 * @author root
 */
abstract class shape {
    protected String color;

    public shape(String color) {
        this.color = color;
    }
    
    public abstract double getArea();
    
   @Override
    public String toString() {
        return "shape[color=" + color + "]";
    }    
}
