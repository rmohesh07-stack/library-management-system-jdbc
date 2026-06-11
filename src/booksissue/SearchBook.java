package booksissue;

import admin.Books;

import java.sql.*;
import java.util.Scanner;

import static database.DBConnection.getConnection;

public class SearchBook {
    int bid;
    String bname;
    String bauthor;
    String bcategory;
    Scanner sc=new Scanner(System.in);

    public void viewallBooks()throws Exception{
       Books b=new Books();
       b.viewBooks();
    }

    public void searchBooksById()throws Exception{
        Connection con=getConnection();
        System.out.print("Enter the Book ID : ");
        bid=sc.nextInt();
        PreparedStatement ps=con.prepareStatement("select * from books where bookid=?");
        ps.setInt(1,bid);
        ResultSet rs=ps.executeQuery();

        if(rs.next()){
        System.out.println("--------------------------------------------------------------------------");
        System.out.printf("%-5s %-25s %-20s %-20s\n",
                "ID", "BOOK NAME", "AUTHOR", "CATEGORY");
        System.out.println("--------------------------------------------------------------------------");
            System.out.printf("%-5s %-25s %-20s %-20s\n",
                    rs.getInt(1),
                    rs.getString(2),
                    rs.getString(3),
                    rs.getString(4)
            );

        }
        else{
            System.out.println("No book found with that ID.........");
        }
        ps.close();
        rs.close();
        con.close();
    }

    public void searchBooksByName()throws Exception{
        Connection con=getConnection();
        System.out.println("Enter the Book Name : ");
        bname=sc.nextLine();
        PreparedStatement ps=con.prepareStatement("select * from books where bookname=?");
        ps.setString(1,bname);
        ResultSet rs=ps.executeQuery();
        if(rs.next()) {
            System.out.println("--------------------------------------------------------------------------");
            System.out.printf("%-5s %-25s %-20s %-20s\n",
                    "ID", "BOOK NAME", "AUTHOR", "CATEGORY");
            System.out.println("--------------------------------------------------------------------------");



                System.out.printf("%-5d %-25s %-20s %-20s\n",
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4)
                );

        }
        else {
            System.out.println("No book found with that Name......");
        }
        ps.close();
        rs.close();
        con.close();
    }

    public void searchBooksByAuthor()throws Exception{
        Connection con=getConnection();
        System.out.print("Enter the Book Author Name : ");
        bauthor=sc.nextLine();
        PreparedStatement ps=con.prepareStatement("select * from books where authorname=?");
        ps.setString(1,bauthor);
        ResultSet rs=ps.executeQuery();
        if(rs.next()) {
            System.out.println("--------------------------------------------------------------------------");
            System.out.printf("%-5s %-25s %-20s %-20s\n",
                    "ID", "BOOK NAME", "AUTHOR", "CATEGORY");
            System.out.println("--------------------------------------------------------------------------");



                System.out.printf("%-5d %-25s %-20s %-20s\n",
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4)
                );

        }
        else{
                System.out.println("No book found with that Author......");
            }
            ps.close();
            rs.close();
            con.close();
        }

    public void searchBooksByCategory()throws Exception{
        Connection con=getConnection();
        System.out.print("Enter the Book Category : ");
        bcategory=sc.nextLine();
        PreparedStatement ps=con.prepareStatement("select * from books where CATEGORY=?");
        ps.setString(1,bcategory);
        ResultSet rs=ps.executeQuery();
        if(rs.next()) {
            System.out.println("--------------------------------------------------------------------------");
            System.out.printf("%-5s %-25s %-20s %-20s\n",
                    "ID", "BOOK NAME", "AUTHOR", "CATEGORY");
            System.out.println("--------------------------------------------------------------------------");



                System.out.printf("%-5d %-25s %-20s %-20s\n",
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        rs.getString(4)
                );

        }
        else {
            System.out.println("No book found with that Category......");
        }
        ps.close();
        rs.close();
        con.close();
    }


}
