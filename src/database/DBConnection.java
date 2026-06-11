package database;
import java.sql.*;

public class DBConnection {
    static  String  url="jdbc:mysql://localhost:3306/librarymanagementsystem";
    static String username="root";
    static  String password="root123";

    public static Connection getConnection() throws Exception{
        return DriverManager.getConnection(url,username,password);
    }
}
