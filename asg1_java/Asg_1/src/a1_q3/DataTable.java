/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package a1_q3;

/**
 *
 * @author root
 */
import java.util.*;

public class DataTable implements Featurable {
    private List<List<String>> data;
    private String foreground, background, font;
    private int rows, cols;

    public DataTable(int r, int c) throws TableException {
        if (r > 200 || c > 200) throw new TableException("Table dimensions cannot exceed 200x200");
        this.rows = r;
        this.cols = c;
        data = new ArrayList<>();
        for (int i = 0; i < r; i++) {
            List<String> row = new ArrayList<>(Collections.nCopies(c, "Empty"));
            data.add(row);
        }
    }

    // Core Functionalities
    public void setCellValue(int r, int c, String val) { data.get(r).set(c, val); }

    public void insertRow(int index) {
        List<String> newRow = new ArrayList<>(Collections.nCopies(cols, "New"));
        data.add(index, newRow);
        rows++;
    }

    public void deleteRow(int index) {
        data.remove(index);
        rows--;
    }

    // Populate from Hashtable
    public void populateFromHash(Hashtable<String, String> source) {
        int r = 0;
        for (String key : source.keySet()) {
            if (r < rows) {
                setCellValue(r, 0, key);
                if (cols > 1) setCellValue(r, 1, source.get(key));
                r++;
            }
        }
    }

    @Override
    public void setProperties(String fg, String bg, String f) {
        this.foreground = fg; this.background = bg; this.font = f;
    }

    @Override
    public String getProperties() {
        return "Font: " + font + " | FG: " + foreground + " | BG: " + background;
    }

    public void display() {
        System.out.println("\n--- Current Table (" + getProperties() + ") ---");
        for (List<String> row : data) {
            System.out.println(row);
        }
    }
}
