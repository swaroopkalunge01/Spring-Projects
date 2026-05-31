package JDBCTemplete;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class EmployeeDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Insert employee
    public void insert(Employee employee) {
        String sql = "INSERT INTO employee (name, salary) VALUES (?, ?)";
        jdbcTemplate.update(sql, employee.getName(), employee.getSalary());
    }

    // Find employee by ID
    public Employee findById(int id) {
        try {
            String sql = "SELECT * FROM employee WHERE id = ?";
            return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Employee.class), id);
        } catch (Exception e) {
            return null; // Handle case when employee not found
        }
    }

    // Update employee
    public void update(Employee employee) {
        String sql = "UPDATE employee SET name = ?, salary = ? WHERE id = ?";
        jdbcTemplate.update(sql, employee.getName(), employee.getSalary(), employee.getId());
    }

    // Delete employee by ID
    public void delete(int id) {
        String sql = "DELETE FROM employee WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}