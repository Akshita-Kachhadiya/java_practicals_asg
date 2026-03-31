/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a1_q5;

/**
 *
 * @author root
 */
import java.util.ArrayList;
import java.util.List;

class Category {
    int id;
    String name;
    Integer parentId;
    List<Category> children; 

    public Category(int id, String name, Integer parentId) {
        this.id = id;
        this.name = name;
        this.parentId = parentId;
        this.children = new ArrayList<>();
    }
}
