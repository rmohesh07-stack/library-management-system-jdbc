package booksreturn;
import java.util.Scanner;
import java.sql.*;
import static database.DBConnection.getConnection;

public class Booksreturn {
    int bid;
    int mid;
    Scanner sc=new Scanner(System.in);
    public void returnBook() throws Exception{
        System.out.print("Enter Book ID : ");
        bid=sc.nextInt();
        System.out.print("Enter Member ID : ");
        mid=sc.nextInt();
        Connection con=getConnection();
        PreparedStatement ps=con.prepareStatement("select * from booksissued where bid=? and mid=?");
        ps.setInt(1,bid);
        ps.setInt(2,mid);
        ResultSet rs=ps.executeQuery();
        if(rs.next()){
            PreparedStatement dps=con.prepareStatement("delete from booksissued where bid=? and mid=?");
            dps.setInt(1,bid);
            dps.setInt(2,mid);
            dps.executeUpdate();
            dps.close();
        }
        else{
            System.out.println("Data Not Found.........");
        }
        ps.close();
        con.close();
        rs.close();
    }
}
