import java.sql.*;
public class DBconnection {
    public static final String url="jdbc:mysql://localhost:3306/studentdb";
    public static final String user="root";
    public static final String password="Chess2211##";
    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(url,user,password);
        }
        catch(Exception e){
            System.out.println("Connection Error : "+e.getMessage());
            return null;
        }
    }
}
