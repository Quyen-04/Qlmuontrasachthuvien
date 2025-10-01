/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buoi5;


import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Ketnoidausach {
    private Connection con;

    public Ketnoidausach() throws ClassNotFoundException,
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
        String sql = "SELECT * FROM `dausach` WHERE `madausach`='" + ms + "'";
        kq = statement.executeQuery(sql);
        return kq;
    }

    public void Update(String mads, String ts,String sl,String theloai,String tg,String nhaxb,String nxb) throws SQLException {
        Statement sta = this.con.createStatement();
        String sql1 = "Update dausach set tensach='" + ts + "' where madausach = '" + mads + "'";
        String sql2 = "Update dausach set soluong='" + sl + "' where madausach = '" + mads + "'";
        String sql3 = "Update dausach set theloai='" + theloai + "' where madausach= '" + mads + "'";
        String sql4 = "Update dausach set tacgia='" + tg + "' where madausach = '" + mads + "'";
        String sql5 = "Update dausach set nhaxb='" + nhaxb + "' where madausach = '" + mads + "'";
        String sql6 = "Update dausach set nxb='" + nxb + "' where madausach = '" + mads + "'";
        sta.executeUpdate(sql1);
        sta.executeUpdate(sql2);
        sta.executeUpdate(sql3);
        sta.executeUpdate(sql4);
        sta.executeUpdate(sql5);
        sta.executeUpdate(sql6);
    }

    public void Insert(String mads, String ts,String sl,String theloai,String tg,String nhaxb,String nxb) throws SQLException {
      //Bổ sung sản phẩm
        Statement sta = this.con.createStatement();
        String sql1 = "Insert into dausach values('" + mads + "','" + ts + "','" + sl + "','" + theloai + "','" + tg + "','" + nhaxb + "','" + nxb + "')";
        sta.executeUpdate(sql1);
    }
    public void Delete(String ms) throws SQLException {
        Statement sta = this.con.createStatement();
        String sql = "DELETE FROM `dausach` WHERE madausach = '" + ms + "'";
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
            ResultSet rs = pt.GetData("dausach");
           while(rs.next()) {
                    dem++;
                }
            System.out.println(dem);
            pt.Close();
        } catch (SQLException sqlException) {
        
        }
                

    }
}
