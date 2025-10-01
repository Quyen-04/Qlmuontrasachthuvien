/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buoi5;


import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Ketnoisach {

    static com.sun.jdi.connect.spi.Connection getConnection() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private Connection con;

    public Ketnoisach() throws ClassNotFoundException,
            SQLException {
        Class.forName("com.mysql.cj.jdbc.Driver");//nap trinh dieu khien
        this.con = DriverManager.getConnection("jdbc:mysql://localhost:3306/qlthuvien", "root", ""); //thuc hien ket noi
    }

    public ResultSet GetData(String tbName) throws SQLException {
        ResultSet kq = null;
        Statement statement = this.con.createStatement();
        String sql = "select * from " + tbName ;
        kq = statement.executeQuery(sql);
        return kq;
    }

    public ResultSet GetData_TK(String ms) throws SQLException {
        ResultSet kq = null;
        Statement statement = this.con.createStatement();
        String sql = "SELECT * FROM `sach` WHERE `masach`='" + ms + "'";
        kq = statement.executeQuery(sql);
        return kq;
    }

    public void Update(String ms, String ts,String tt,String mads) throws SQLException {
        Statement sta = this.con.createStatement();
        String sql1 = "Update sach set tensach='" + ts + "' where masach = '" + ms + "'";
        String sql2 = "Update sach set trangthai='" + tt + "' where masach = '" + ms + "'";
        String sql3 = "Update sach set madausach='" + mads + "' where masach= '" + ms + "'";
        sta.executeUpdate(sql1);
        sta.executeUpdate(sql2);
        sta.executeUpdate(sql3);
    }

    public void Insert(String ms, String ts,String tt,String mads) throws SQLException {
      //Bổ sung sản phẩm
        Statement sta = this.con.createStatement();
        String sql1 = "Insert into sach values('" + ms + "','" + ts + "','" + tt + "','" + mads + "')";
        sta.executeUpdate(sql1);
    }
    public void Delete(String ms) throws SQLException {
        Statement sta = this.con.createStatement();
        String sql = "DELETE FROM `sach` WHERE masach = '" + ms + "'";
        sta.executeUpdate(sql);
    }

    public void Close() throws SQLException {
        if (this.con != null) {
            this.con.close();
        }
    }

    public static void main(String[] args) throws ClassNotFoundException,
            SQLException {
        // TODO code application logic here
        int dem = 0;
        try {
            Ketnoidausach pt = new Ketnoidausach();
            ResultSet rs = pt.GetData("sach");
           while(rs.next()) {
                    dem++;
                }
            System.out.println(dem);
            pt.Close();
        } catch (SQLException sqlException) {
        
        }
                

    }
}
