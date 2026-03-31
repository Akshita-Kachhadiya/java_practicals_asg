/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.asg2_java.connection;

import java.sql.*;

/**
 *
 * @author root
 */
public class DbConnection {
    public static Connection getConnection(){
        Connection con = null;
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            return DriverManager.getConnection("jdbc:mysql://localhost:3306/fashion_store","root","root");
                    
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
    }
}
