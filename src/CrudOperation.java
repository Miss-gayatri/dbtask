import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

 class CurdOperation {
    public static void main(String[] args) {

        //database details
        String url = "jdbc:mysql://localhost:3306/studentdb";
        String username = "root";
        String password = "galaxy@123";
        Scanner sc = new Scanner(System.in);

        try {

            //load driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            //create connection
            Connection con = DriverManager.getConnection(url, username, password);

            while (true) {

                System.out.println("\n--options--");
                System.out.println("1.for insert");
                System.out.println("2.for update");
                System.out.println("3.for delete");
                System.out.println("4.for select");
                System.out.println("you choosed : ");

                int choise = sc.nextInt();

                switch (choise) {
                    case 1:
                        System.out.println("Enter id :");
                        int id = sc.nextInt();
                        System.out.println("Enter name:");
                        String name = sc.next();
                        System.out.println("Enter course: ");
                        String course =sc.next();
                        System.out.println("Enter age: ");
                        int age = sc.nextInt();


                        PreparedStatement psInsert = con.prepareStatement("INSERT INTO std_details values(?,?,?,?)");


                        psInsert.setInt(1, id);
                        psInsert.setString(2, name);
                        psInsert.setString(4,course);
                        psInsert.setInt(3, age);

                        int rs = psInsert.executeUpdate();
                        System.out.println("Record Inserted");
                        break;

                    //Update
                    case 2:

                        System.out.println("Enter id to update: ");
                        int idd = sc.nextInt();
                        System.out.print("Enter new Age: ");
                        int newAge = sc.nextInt();

                        PreparedStatement psUpdate =
                                con.prepareStatement(
                                        "UPDATE std_details SET age=? WHERE id=?");

                        psUpdate.setInt(1, newAge);
                        psUpdate.setInt(2, idd);

                        psUpdate.executeUpdate();
                        System.out.println("Record Updated");
                        break;

                    // DELETE
                    case 3:
                        System.out.print("Enter ID to delete: ");
                        int iddd = sc.nextInt();

                        PreparedStatement psDelete =
                                con.prepareStatement(
                                        "DELETE FROM std_details WHERE id=?");

                        psDelete.setInt(1, iddd);
                        psDelete.executeUpdate();
                        System.out.println("Record Deleted");
                        break;

                    // SELECT
                    case 4:
                        PreparedStatement st = con.prepareStatement("SELECT * FROM std_details");
                        ResultSet rss = st.executeQuery();

                        while (rss.next()) {
                            System.out.println(
                                    rss.getInt(1) + " " + rss.getString(2) + " " + rss.getInt(3));

                        }
                        break;

                    // EXIT
                    case 5:
                        con.close();
                        System.out.println("Program Ended");

                    default:
                        System.out.println("Invalid Choice");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


