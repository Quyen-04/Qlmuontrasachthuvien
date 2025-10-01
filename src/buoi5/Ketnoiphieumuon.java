/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buoi5;


import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Ketnoiphieumuon {

    private Connection con;

    public Ketnoiphieumuon() throws ClassNotFoundException,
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

    public ResultSet GetData_TK(String pm) throws SQLException {
        ResultSet kq = null;
        Statement statement = this.con.createStatement();
        String sql = "SELECT * FROM `phieumuon` WHERE `mapm`='" + pm + "'";
        kq = statement.executeQuery(sql);
        return kq;
    }

    public void Update(String mapm, String nm,String ht,String mas,String manm,String nt) throws SQLException {
        Statement sta = this.con.createStatement();
        String sql1 = "Update phieumuon set ngaymuon='" + nm + "' where mapm = '" + mapm + "'";
        String sql2 = "Update phieumuon set hantra='" + ht + "' where mapm = '" + mapm + "'";
        String sql3 = "Update phieumuon set masach='" + mas + "' where mapm = '" + mapm + "'";
        String sql4 = "Update phieumuon set manm='" + manm + "' where mapm = '" + mapm + "'";
        String sql5 = "Update phieumuon set ngaytra='" + nt + "' mapm = '" + mapm + "'";
        sta.executeUpdate(sql1);
        sta.executeUpdate(sql2);
        sta.executeUpdate(sql3);
        sta.executeUpdate(sql4);
        sta.executeUpdate(sql5);
    }

    public void Insert(String mapm, String nm,String ht,String mas,String manm,String nt) throws SQLException {
      //Bổ sung sản phẩm
        Statement sta = this.con.createStatement();
        String sql1 = "Insert into phieumuon values('" + mapm + "','" + nm + "','" + ht + "','" + mas + "','" + manm + "','" + nt + "')";
        sta.executeUpdate(sql1);
    }
    public void Delete(String pm) throws SQLException {
        Statement sta = this.con.createStatement();
        String sql = "DELETE FROM `phieumuon` WHERE mapm = '" + pm + "'";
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
            ResultSet rs = pt.GetData("phieumuon");
           while(rs.next()) {
                    dem++;
                }
            System.out.println(dem);
            pt.Close();
        } catch (SQLException sqlException) {
        
        }
                

    }
}
