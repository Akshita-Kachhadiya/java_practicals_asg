/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a1_q1;

/**
 *
 * @author root
 */
public class triangle extends shape{
    private int base, height;

    public triangle(String color, int base, int height) {
        super(color);
        this.base = base;
        this.height = height;
    }
    
    @Override
    public double getArea() {
        return 0.5 * base * height;
    }

    @Override
    public String toString() {
        return "triangle[base=" + base + ",height=" + height + "," + super.toString() + "]";
    }
}
