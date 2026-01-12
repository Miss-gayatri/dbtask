import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class Update {
    public static void main(String[] args) {
        System.out.println("Gayatri Gotmare");
        System.out.println("Batch:1, Branch:CSE");
        String url = "jdbc:mysql://localhost:3306/college";
        String username = "root";
        String password = "galaxy@123";

        //create statement
        Scanner scan = new Scanner(System.in);//Scanner is a class which is used to take input from user
        System.out.print("Enter Student id:");//This is the message which user will see and give the input
        int id = scan.nextInt();//here int is data type,id is variable and scan methods reads an integer value from user
        System.out.print("Enter Student Marks:");//This is the message which user will see and give the input
        String marks = scan.next();//here String is data type,marks is variable and scan methods reads an string value from user


        try {
            // 1. Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");//Registering a driver tells JDBC which database driver to use so it can establish a connection.

            // 2. Create Connection
            Connection con = DriverManager.getConnection(url, username, password);//meaning of this line is connect our Java program to the database so we can work with data.

            PreparedStatement update = con.prepareStatement("Update Student set marks =? where id=?");
            //update.setInt or update.setString is used because at the place of placeholder(?) we need to give the value,so index return place of value and id and marks  tells which value to be updated
            update.setString(1, marks);
            update.setInt(2, id);
            int count = update.executeUpdate();// this is use to execute DML,DDL queries which will return int value

            con.close();//Closing of connection
            System.out.println(count + ":Record updated Successfully");// If the rows are updated in the table this message will be displayed
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
