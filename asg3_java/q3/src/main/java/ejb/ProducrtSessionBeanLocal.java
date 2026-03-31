/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/SessionLocal.java to edit this template
 */
package ejb;

import jakarta.ejb.Local;
import java.sql.ResultSet;

/**
 *
 * @author root
 */
@Local
public interface ProducrtSessionBeanLocal {
   
    public void addProduct(String name,double price,int stock,int cid);
    public void addCategory(String name);
    
    public ResultSet getProducts();
    public ResultSet getCategories();
    
    public void deleteProduct(int id);
}
