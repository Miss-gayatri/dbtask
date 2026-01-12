import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Delete {
    public static void main(String[] args) {
        System.out.println("Gayatri Gotmare");
        System.out.println("Batch:1, Branch:CSE");
        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "galaxy@123";

        try {
            // 1. Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");//Registering a driver tells JDBC which database driver to use so it can establish a connection.

            // 2. Create Connection
            Connection con = DriverManager.getConnection(url, username, password);//meaning of this line is connect our Java program to the database so we can work with data.

            // Take input from user
            Scanner sc = new Scanner(System.in);//Scanner is a class which is used to take input from user
            System.out.print("Enter Student id:");//This is the message which user will see and give the input
            int id = sc.nextInt();//here int is data type,id is variable and scan methods reads an integer value from user

            // PreparedStatement
            PreparedStatement delete = con.prepareStatement("Delete from Student where id = ?");

            delete.setInt(1, id);

            int count = delete.executeUpdate();

            //close connection
            con.close(); //safely closes the database connection and releases resources, preventing memory leaks.
            System.out.println(count + ":Record deleted Successfully");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
