import java.sql.*;

public class EmployeeDAO {

    public void addEmployee(Employee emp) {

        String sql =
                "INSERT INTO employee(name, department, salary) VALUES(?,?,?)";

        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement pst =
                     con.prepareStatement(sql)) {

            pst.setString(1, emp.getName());
            pst.setString(2, emp.getDepartment());
            pst.setDouble(3, emp.getSalary());

            pst.executeUpdate();

            System.out.println("Employee Added");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewEmployees() {

        String sql = "SELECT * FROM employee";

        try (Connection con =
                     DBConnection.getConnection();

             Statement st =
                     con.createStatement();

             ResultSet rs =
                     st.executeQuery(sql)) {

            while (rs.next()) {

                System.out.println(
                        rs.getInt("id") + " | " +
                                rs.getString("name") + " | " +
                                rs.getString("department") + " | " +
                                rs.getDouble("salary"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void deleteEmployee(int id) {

        String sql =
                "DELETE FROM employee WHERE id=?";

        try (Connection con =
                     DBConnection.getConnection();

             PreparedStatement pst =
                     con.prepareStatement(sql)) {

            pst.setInt(1, id);

            pst.executeUpdate();

            System.out.println("Employee Deleted");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}