import java.sql.*;
public class CRUDExample {
    private static final String JDBC_URL = "jdbc:mysql://localhost:3306/exp5";
    private static final String USERNAME = "Tiger";
    private static final String PASSWORD = "chinna";
    public static void main(String[] args) {
        try (Connection connection = DriverManager.getConnection(JDBC_URL, USERNAME, PASSWORD)) {
        createRecord(connection, "Happy junnu", 50000);
            readRecords(connection);
            updateRecord(connection, 1, "Happy Updated", 55000);
            readRecords(connection);
            deleteRecord(connection, 1);
            readRecords(connection);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    private static void createRecord(Connection conn, String name, int salary) throws SQLException {
        String sql = "INSERT INTO employees (name, salary) VALUES (?, ?)";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ps.setInt(2, salary);
            ps.executeUpdate();
            System.out.println("Record created successfully.");
        }
    }
    private static void readRecords(Connection conn) throws SQLException {
        String sql = "SELECT * FROM employees";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            System.out.println("ID\tName\tSalary");
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int salary = rs.getInt("salary");
                System.out.println(id + "\t" + name + "\t" + salary);
            }
            System.out.println();
        }
    }
    private static void updateRecord(Connection conn, int id, String newName, int newSalary) throws SQLException {
        String sql = "UPDATE employees SET name = ?, salary = ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newName);
            ps.setInt(2, newSalary);
            ps.setInt(3, id);
            ps.executeUpdate();
            System.out.println("Record updated successfully.");
        }
    }
    private static void deleteRecord(Connection conn, int id) throws SQLException {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Record deleted successfully.");
        }
    }
}
