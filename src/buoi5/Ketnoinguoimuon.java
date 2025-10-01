/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package buoi5;


import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;


public class Ketnoinguoimuon {

    private Connection con;

    public Ketnoinguoimuon() throws ClassNotFoundException,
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
    public ResultSet GetData_TK(String manm) throws SQLException {
        ResultSet kq = null;
        Statement statement = this.con.createStatement();
        String sql = "SELECT * FROM `nguoimuon` WHERE `manm`='" + manm + "'";
        kq = statement.executeQuery(sql);
        return kq;
    }

    public void Update(String manm, String tennm,String dc,String sdt, String gmail) throws SQLException {
        Statement sta = this.con.createStatement();
        String sql1 = "Update nguoimuon set tennm='" + tennm + "' where manm = '" + manm + "'";
        String sql2 = "Update nguoimuon set diachi='" + dc + "' where manm = '" + manm + "'";
        String sql3 = "Update nguoimuon set sdt='" + sdt + "' where manm = '" + manm + "'";
        String sql4 = "Update nguoimuon set gmail='" + gmail + "' where manm = '" + manm + "'";
        sta.executeUpdate(sql1);
        sta.executeUpdate(sql2);
        sta.executeUpdate(sql3);
        sta.executeUpdate(sql4);
    }

    public void Insert(String manm, String tennm,String dc,String sdt, String gmail) throws SQLException {
      //Bổ sung sản phẩm
        Statement sta = this.con.createStatement();
        String sql1 = "Insert into nguoimuon values('" + manm + "','" + tennm + "','" + dc + "','" + sdt + "','" + gmail + "')";
        sta.executeUpdate(sql1);
    }
    public void Delete(String manm) throws SQLException {
        Statement sta = this.con.createStatement();
        String sql = "DELETE FROM `nguoimuon` WHERE manm = '" + manm + "'";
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
            ResultSet rs = pt.GetData("nguoimuon");
           while(rs.next()) {
                    dem++;
                }
            System.out.println(dem);
            pt.Close();
        } catch (SQLException sqlException) {
        
        }
                

    }
}
