import java.sql.*;
import java.util.Scanner;

public class StudentManager {

    public static void main(String[] args) {

        try {
            Connection con = DriverManager.getConnection(DBConfigStd.url,
                    DBConfigStd.username,
                    DBConfigStd.password
            );

            Scanner sc= new Scanner(System.in);

            while(true)
            {
                System.out.println("\n=== STUDENT MANAGEMENT SYSTEM ===");
                System.out.println("1. Insert Student");

                System.out.println("2. Update Marks");
                System.out.println("3. Delete Student");
                System.out.println("4. Search Student");
                System.out.println("5. Exit");
                System.out.println("Enter your choice: ");
                int choice = sc.nextInt();
                switch (choice)
                {
                    case 1: // insert
                        System.out.println("Enter Student roll number: ");
                        int roll = sc.nextInt();
                        System.out.println("Enter Student name: ");
                        String name = sc.next();
                        System.out.println("Enter Student marks: ");
                        double marks = sc.nextDouble();

                        // Query : insert into student values (roll, name, marks);

                        PreparedStatement ps= con.prepareStatement("insert into student values(?,?,?)");
                        ps.setInt(1, roll);
                        ps.setString(2, name);
                        ps.setDouble(3, marks);

                        int rows= ps.executeUpdate();
                        System.out.println(rows+" rows inserted");
                        break;


                    case 2:  // update
                        System.out.println("Enter roll number to update: ");
                        int Up_Roll = sc.nextInt();
                        System.out.println("Enter New Marks: ");
                        double newMarks = sc.nextDouble();
                        PreparedStatement ps1 = con.prepareStatement("update student set marks=? where rollno=?");
                        ps1.setDouble(1, newMarks);
                        ps1.setInt(2, Up_Roll);

                        int updatd = ps1.executeUpdate();

                        if (updatd!=0)
                        {
                            System.out.println("Record updated");
                        }
                        else
                        {
                            System.out.println("Roll number not found");
                        }
                        break;

                    case 3: // delete
                        System.out.println("Enter the roll number to delete : ");
                        int Del_Roll = sc.nextInt();
                        PreparedStatement ps2 = con.prepareStatement("delete from student where rollno=?");
                        ps2.setInt(1, Del_Roll);
                        int deleted = ps2.executeUpdate();
                        if (deleted!=0)
                        {
                            System.out.println("Roll number deleted");
                        }
                        else {
                            System.out.println("Roll number not found");
                        }
                        break;

                    case 4:  // search
                        System.out.println("Enter student roll number to search : ");
                        int Search_Roll = sc.nextInt();
                        PreparedStatement ps3 = con.prepareStatement("select * from student where rollno=?");
                        ps3.setInt(1, Search_Roll);
                        ResultSet rs = ps3.executeQuery();
                        if(rs.next()){
                            System.out.println("Data Found: "+rs.getInt(1)+" | "+rs.getString(2)+" | "+rs.getDouble(3));
                        }
                        else {
                            System.out.println("Student not found");
                        }
                        break;

                    case 5:
                        System.out.println("Exiting.......");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid choice. Please try again");


                }


            }


        }
        catch (SQLException e) {

            System.out.println("Database Error: "+e.getMessage());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
