import java.sql.*;

public class Main {
    public static void main(String[] args) {
        try {
            // 1. Load the JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2. Establish the connection
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/studentdb", "root", "password");

            // 3. INSERT a new student
            String insertQuery = "INSERT INTO students (id, name, marks) VALUES (?, ?, ?)";
            PreparedStatement insertStmt = con.prepareStatement(insertQuery);
            insertStmt.setInt(1, 1);
            insertStmt.setString(2, "Rahul");
            insertStmt.setInt(3, 85);
            insertStmt.executeUpdate();
            System.out.println("Record inserted.");

            // 4. SELECT all students
            Statement stmt = con.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM students");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id") +
                                   ", Name: " + rs.getString("name") +
                                   ", Marks: " + rs.getInt("marks"));
            }

            // 5. UPDATE a student record
            String updateQuery = "UPDATE students SET marks = ? WHERE id = ?";
            PreparedStatement updateStmt = con.prepareStatement(updateQuery);
            updateStmt.setInt(1, 90);
            updateStmt.setInt(2, 1);
            updateStmt.executeUpdate();
            System.out.println("Record updated.");

            // 6. DELETE a student
            String deleteQuery = "DELETE FROM students WHERE id = ?";
            PreparedStatement deleteStmt = con.prepareStatement(deleteQuery);
            deleteStmt.setInt(1, 1);
            deleteStmt.executeUpdate();
            System.out.println("Record deleted.");

            // 7. Close connection
            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
