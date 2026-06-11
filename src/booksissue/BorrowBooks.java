package booksissue;
import java.sql.*;
import java.util.Scanner;
import static database.DBConnection.getConnection;

public class BorrowBooks {
    int bid;
    int mid;
    String issuedate;
    Scanner sc=new Scanner(System.in);


    public void issueBook() throws Exception {
        Connection con = getConnection();
        System.out.print("Enter the Book ID : ");
        bid = sc.nextInt();
        System.out.print("Enter the Member ID : ");
        mid = sc.nextInt();
        PreparedStatement cps = con.prepareStatement("select * from booksissued where bid=? and mid=?");
        cps.setInt(1, bid);
        cps.setInt(2, mid);
        ResultSet rs = cps.executeQuery();
        if (rs.next()) {
            System.out.println("Already Borrowed Book........");
        } else {
            System.out.print("Enter the Issue Date : ");
            issuedate = sc.next();
            PreparedStatement ps = con.prepareStatement("insert into booksissued values(?,?,?)");
            ps.setInt(1, mid);
            ps.setInt(2, bid);
            ps.setString(3, issuedate);
            ps.executeUpdate();
            ps.close();
        }
        cps.close();
        rs.close();
        con.close();

    }

}
