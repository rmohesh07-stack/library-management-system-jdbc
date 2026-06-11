package admin;
import com.mysql.cj.protocol.Resultset;

import java.sql.*;
import java.util.Scanner;

import static database.DBConnection.getConnection;

public class Books {
    int bid;
    String bname;
    String bauthor;
    String bcategory;
    Scanner sc=new Scanner(System.in);

    public void addBook() throws Exception{
        Connection con=getConnection();
        System.out.print("Enter the Book Name : ");
        bname=sc.nextLine();
        System.out.print("Enter the Author Name : ");
        bauthor= sc.nextLine();
        System.out.print("Enter the Category : ");
        bcategory=sc.nextLine();
        PreparedStatement ps=con.prepareStatement("insert into books (bookname,authorname,category) values(?,?,?)");
        ps.setString(1,bname);
        ps.setString(2,bauthor);
        ps.setString(3,bcategory);
        ps.executeUpdate();
        ps.close();
        con.close();
        System.out.println("Book added successfully...........");
    }


    public void updateBook() throws Exception {
        Connection con = getConnection();
        System.out.print("Enter the Book Id to Update : ");
        bid = sc.nextInt();
        sc.nextLine();
        PreparedStatement ps = con.prepareStatement("select * from books where bookid=?");
        ps.setInt(1, bid);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            System.out.print("Enter the Book Name : ");
            bname = sc.nextLine();
            System.out.print("Enter the Author Name : ");
            bauthor = sc.nextLine();
            System.out.print("Enter the Category : ");
            bcategory = sc.nextLine();
            PreparedStatement ups = con.prepareStatement("update books set bookname=?,authorname=?,category=? where bookid=?");
            ups.setString(1, bname);
            ups.setString(2, bauthor);
            ups.setString(3, bcategory);
            ups.setInt(4, bid);
            ups.executeUpdate();
            ups.close();
            con.close();
            System.out.println("Book updated successfully...........");
        } else {
            System.out.println("Book ID not found................");
        }
    }
        public void deleteBooks() throws Exception{
         Connection con=getConnection();
            System.out.print("Enter the Book Id to Delete : ");
            bid=sc.nextInt();
            PreparedStatement ps=con.prepareStatement("select * from books where bookid=?");
            ps.setInt(1,bid);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                PreparedStatement dps=con.prepareStatement("delete from books where bookid=?");
                dps.setInt(1,bid);
                dps.executeUpdate();
                dps.close();
                con.close();
                System.out.println("Book deleted successfully...........");
            }
            else{
                System.out.println("Book ID not found................");
            }

        }

        public void viewBooks() throws Exception{
            Connection con=getConnection();
            Statement st=con.createStatement();
            ResultSet rs=st.executeQuery("select * from books");
            System.out.println("--------------------------------------------------------------------------");
            System.out.printf("%-5s %-25s %-20s %-20s\n",
                    "ID", "BOOK NAME", "AUTHOR", "CATEGORY");
            System.out.println("--------------------------------------------------------------------------");

            while(rs.next()) {

                System.out.printf("%-5d %-25s %-20s %-20s\n",

                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4)

                );
            }
        }
    }

