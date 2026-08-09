import java.sql.*;

public class MetaDataDemo {

    public static void main(String[] args) {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/testdb",
                    "root",
                    "Piyush@1210"
            );

            //===========================================================
            // part-1 Database MetaData (info about the software)
            //===========================================================
            DatabaseMetaData metaData = connection.getMetaData();
            System.out.println("===Database info====");
            System.out.println("Driver name: " + metaData.getDriverName());
            System.out.println("Driver version: " + metaData.getDriverVersion());
            System.out.println("Logged in user: "+ metaData.getUserName());
            System.out.println("Database URL: "+ metaData.getURL());

            //===========================================================
            // part-2 ResultMetaData (info about the software)
            //===========================================================
            Statement statement=connection.createStatement();
            ResultSet rs = statement.executeQuery("select * from emp");
            ResultSetMetaData rsmd = rs.getMetaData();
            System.out.println("=== Table (ResultSet) Info ===");

            //1. How many columns are in this table?
            int totalColumn = rsmd.getColumnCount();
            System.out.println("Total Column : " + totalColumn);

            // 2. What are the names and types of columns ?
            System.out.println("---------------------------------------------");
            System.out.println("Col Index  | Column Name  | Column Type");
            System.out.println("---------------------------------------------");

            // loop from 1 to toal column
            for(int i=1;i<=totalColumn;i++){
                System.out.println(

                );
            }

        }
        // code github pe h mujhe vhi se pull krna h
        catch (Exception e) {
            e.printStackTrace();
        }

    }
}
