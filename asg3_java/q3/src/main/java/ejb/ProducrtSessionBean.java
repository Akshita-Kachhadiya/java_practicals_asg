/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatelessEjbClass.java to edit this template
 */
package ejb;

import jakarta.annotation.Resource;
import jakarta.ejb.Stateless;
import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.sql.DataSource;

/**
 *
 * @author root
 */
@Stateless
public class ProducrtSessionBean implements ProducrtSessionBeanLocal {

    @Resource(lookup = "prodRes")
    public DataSource ds;

    @Override
    public void addProduct(String name, double price, int stock, int cid) {
        Connection con;
        try {

            con = ds.getConnection();
            PreparedStatement ps = con.prepareStatement("insert into ProductMaster(product_name,price,stock,category_id) values(?,?,?,?)");
            ps.setString(1, name);
            ps.setDouble(2, price);
            ps.setInt(3, stock);
            ps.setInt(4, cid);

            ps.executeUpdate();
            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    @Override
    public void addCategory(String name) {
        Connection con;
        try {

            con = ds.getConnection();
            PreparedStatement ps = con.prepareStatement("insert into CategoryMaster(category_name) values(?)");
            ps.setString(1, name);

            ps.executeUpdate();
            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override
    public ResultSet getProducts() {
        Connection con;
        try {

            con = ds.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from ProductMaster");

            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public ResultSet getCategories() {
        Connection con;
        try {

            con = ds.getConnection();
            PreparedStatement ps = con.prepareStatement("select * from CategoryMaster");

            return ps.executeQuery();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public void deleteProduct(int id) {
        try {

            Connection con = ds.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "delete from ProductMaster where product_id=?");

            ps.setInt(1, id);

            ps.executeUpdate();

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
