/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/J2EE/EJB40/StatefulEjbClass.java to edit this template
 */
package ejb;

import javax.sql.DataSource;
import jakarta.annotation.Resource;
import jakarta.ejb.Stateful;
import java.sql.*;

/**
 *
 * @author root
 */
@Stateful
public class ClientTimerSessionBean implements ClientTimerSessionBeanLocal {

    @Resource(lookup = "jdbc/currencydb")
    private DataSource ds;

    public int updateVisit(String ip) {

        int count = 0;

        try {

            Connection con = ds.getConnection();

            PreparedStatement ps = con.prepareStatement(
                    "SELECT visit_count FROM visit_record WHERE ip_address=?");

            ps.setString(1, ip);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                count = rs.getInt("visit_count") + 1;

                PreparedStatement ps2 = con.prepareStatement(
                        "UPDATE visit_record SET visit_count=? WHERE ip_address=?");

                ps2.setInt(1, count);
                ps2.setString(2, ip);

                ps2.executeUpdate();

            } else {

                count = 1;

                PreparedStatement ps3 = con.prepareStatement(
                        "INSERT INTO visit_record VALUES(?,?)");

                ps3.setString(1, ip);
                ps3.setInt(2, count);

                ps3.executeUpdate();
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return count;
    }
}
