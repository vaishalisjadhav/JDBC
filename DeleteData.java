import java.sql.*;

public class DeleteData {
    public static void main(String[] args) {

        //Database URL
        String url = "jdbc:mysql://localhost:3306/JDBC";

        //Database credentials
        String username = "root";
        String password = "9777";

        //Query which you want to delete
        String query= "delete from emp where id=106;";


        try {
            Class.forName("com.mysql.jdbc.Driver");
            System.out.println("Drivers loaded successfully");
        } catch (ClassNotFoundException e){
            System.err.println(e.getMessage());
        }

        //Establish the connection
        try{
            Connection con= DriverManager.getConnection(url, username, password);
            System.out.println("Connection established successfully");
            Statement stmt= con.createStatement();
            int rowsaffected= stmt.executeUpdate(query);

            if (rowsaffected>0){
                System.out.println("Data deletion successful " + rowsaffected + " rows affected");
            } else {
                System.out.println("Data deletion failed");
            }



            //Closing connections
            stmt.close();
            con.close();
            System.out.println("Connection closed successully");

        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}