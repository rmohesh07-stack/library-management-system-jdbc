package admin;
import java.sql.*;
import java.util.Scanner;

import static database.DBConnection.getConnection;

public class Members {
    int mid;
    String mname;
    String mmobile;
    String memail;
    Scanner sc=new Scanner(System.in);

    public void addMember() throws Exception{
        Connection con=getConnection();
            System.out.print("Enter Name : ");
            mname=sc.nextLine();
            System.out.print("Enter the Mobile Number : ");
            mmobile=sc.nextLine();
            System.out.print("Enter Email Address : ");
            memail=sc.nextLine();
            PreparedStatement ps=con.prepareStatement("select * from members where name=? and mobile=? and email=? ");
            ps.setString(1,mname);
            ps.setString(2,mmobile);
            ps.setString(3,memail);
            ResultSet rs=ps.executeQuery();
            if(rs.next()){
                System.out.println("Member already exists.............");

            }
            else{
                PreparedStatement aps=con.prepareStatement("insert into members (name,mobile,email) values(?,?,?)");
                 aps.setString(1,mname);
                 aps.setString(2,mmobile);
                 aps.setString(3,memail);
                 aps.executeUpdate();
                 aps.close();

            }
                ps.close();
                rs.close();
               con.close();
             System.out.println("Member added successfully............");
    }

      public void updateMember() throws Exception{
        Connection con=getConnection();
          System.out.print("Enter the Member ID to Update : ");
          mid=sc.nextInt();
          sc.nextLine();
          PreparedStatement ps=con.prepareStatement("select * from members where id=? ");
          ps.setInt(1,mid);
          ResultSet rs=ps.executeQuery();
          if(rs.next()){
              System.out.print("Enter Name : ");
              mname=sc.nextLine();
              System.out.print("Enter Mobile Number : ");
              mmobile=sc.nextLine();
              System.out.print("Enter Email Address : ");
              memail=sc.nextLine();
              PreparedStatement ups=con.prepareStatement("update members set name=?,mobile=?,email=? where id=?");
              ups.setString(1,mname);
              ups.setString(2,mmobile);
              ups.setString(3,memail);
              ups.setInt(4,mid);
              ups.executeUpdate();
              ups.close();
          }
          else{
              System.out.println("Member ID does not found............");
          }
          ps.close();
          rs.close();
          con.close();
      }

      public void deleteMember() throws Exception{
        Connection con=getConnection();
          System.out.print("Enter the Id to Delete : ");
          mid=sc.nextInt();
          PreparedStatement ps=con.prepareStatement("select * from members where id=? ");
          ps.setInt(1,mid);
          ResultSet rs=ps.executeQuery();
          if(rs.next()){
              PreparedStatement dps=con.prepareStatement("delete from members where id=?");
              dps.setInt(1,mid);
              dps.executeUpdate();
              dps.close();
              System.out.println("Member deleted successfully............");
          }
          else{
              System.out.println("Member ID does not found............");
          }
          ps.close();
          rs.close();
          con.close();
      }
      public void viewMembers() throws Exception{
        Connection con=getConnection();
        Statement st=con.createStatement();
        ResultSet rs=st.executeQuery("select * from members");
          System.out.println("--------------------------------------------------------------------------------");
          System.out.printf("%-5s %-20s %-20s %-20s\n","ID ","NAME ","MOBILE NO ","EMAIL ADDRESS");
          System.out.println("--------------------------------------------------------------------------------");
          while(rs.next()){
            System.out.printf("%-5s %-20s %-20s %-20s\n",rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4));
        }
          System.out.println("--------------------------------------------------------------------------------");
    }


}
