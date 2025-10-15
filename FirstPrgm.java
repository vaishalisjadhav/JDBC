import java.sql.*;

public class FirstPrgm {
    public static void main(String[] args) {

        //Database URL
        String url = "jdbc:mysql://localhost:3306/JDBC";

        //Database credentials
        String username = "root";
        String password = "9777";

        //Query which you want to execute
        String query= "Select * from emp";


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
            ResultSet rs = stmt.executeQuery(query);

            while(rs.next()){
                int id= rs.getInt("id");
                String name= rs.getString("name");
                String job_title= rs.getString("job_title");
                double salary= rs.getDouble("salary");

                //Output
                System.out.println();
                System.out.println("====================================");
                System.out.println("ID: "+id);
                System.out.println("Name: "+name);
                System.out.println("Job Title: "+job_title);
                System.out.println("Salary: "+salary);
            }

            //Closing connections
            rs.close();
            stmt.close();
            con.close();

        } catch (SQLException e){
            System.out.println(e.getMessage());
        }
    }
}