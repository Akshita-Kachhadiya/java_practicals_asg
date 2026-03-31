/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a1_q3;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Enter initial rows and columns: ");
            DataTable table = new DataTable(sc.nextInt(), sc.nextInt());

            while (true) {
                System.out.println("\n1. Set Cell  2. Insert Row  3. Set Format  4. Populate (Hash)  5. View  6. Exit");
                int choice = sc.nextInt();
                if (choice == 6) break;

                switch (choice) {
                    case 1:
                        System.out.print("Enter row, col, value: ");
                        table.setCellValue(sc.nextInt(), sc.nextInt(), sc.next());
                        break;
                    case 3:
                        table.setProperties("Green", "Black", "Arial");
                        System.out.println("Format Applied.");
                        break;
                    case 4:
                        Hashtable<String, String> h = new Hashtable<>();
                        h.put("ID_01", "John"); h.put("ID_02", "Jane");
                        table.populateFromHash(h);
                        break;
                    case 5:
                        table.display();
                        break;
                }
            }
        } catch (TableException e) {
            System.out.println("Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Invalid Input.");
        }
    }
}