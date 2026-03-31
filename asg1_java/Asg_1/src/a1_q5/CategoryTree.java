/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a1_q5;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author root
 */
public class CategoryTree {
    public static void main(String[] args) {
        // 1. Initialize the ArrayList with your data
        List<Category> allCategories = new ArrayList<>();
        allCategories.add(new Category(1, "Clothing", null));
        allCategories.add(new Category(2, "Male Clothing", 1));
        allCategories.add(new Category(3, "Female Clothing", 1));
        allCategories.add(new Category(4, "Shirts", 2));
        allCategories.add(new Category(5, "Dress Material", 3));
        allCategories.add(new Category(6, "Trousers", 2));
        allCategories.add(new Category(7, "Gowns", 3));
        allCategories.add(new Category(8, "Silk Dress Material", 5));
        allCategories.add(new Category(9, "T-Shirts", 4));
        allCategories.add(new Category(10, "Full-Arm Shirts", 4));
        allCategories.add(new Category(11, "Patiala-Dress", 5));

        // 2. Build the Tree Structure
        List<Category> rootCategories = new ArrayList<>();

        for (Category child : allCategories) {
            if (child.parentId == null) {
                rootCategories.add(child);
            } else {
                for (Category parent : allCategories) {
                    if (parent.id == child.parentId) {
                        parent.children.add(child);
                        break;
                    }
                }
            }
        }

        // 3. Print the Tree
        System.out.println("Category Hierarchy Tree:");
        for (Category root : rootCategories) {
            printTree(root, 0);
        }
    }

    // Recursive method to print with indentation
    public static void printTree(Category node, int level) {
        String indent = "  ".repeat(level); // Indentation based on depth
        System.out.println(indent + "-" + node.name);
        
        for (Category child : node.children) {
            printTree(child, level + 1);
        }
    }
}
