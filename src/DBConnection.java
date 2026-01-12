import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static void main(String[] args){
        System.out.println("Gayatri Gotmare");
        System.out.println("Batch:1, Branch:CSE");
        String mysqlDriver = "com.mysql.cj.jdbc.Driver";
        String mysqlUrl = "jdbc:mysql://localhost:3306/college";
        String userName ="root";
        String password ="galaxy@123";
        try {
            //Register Driver
            Class.forName(mysqlDriver);//Registering a driver tells JDBC which database driver to use so it can establish a connection.
            //Create Connection
            Connection con = DriverManager.getConnection(mysqlUrl, userName, password);//meaning of this line is connect our Java program to the database so we can work with data.
            System.out.println("CONNECTION SUCCESSFUL..");
            //connection close
            con.close(); //safely closes the database connection and releases resources, preventing memory leaks.
        }
        catch (Exception e){
            e.printStackTrace();
        }
        }
    }