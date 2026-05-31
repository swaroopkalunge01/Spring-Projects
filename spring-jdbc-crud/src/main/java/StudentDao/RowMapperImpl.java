package StudentDao;

import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;
import SimpleJDBC.Student;

public class RowMapperImpl implements RowMapper<Student> {
    
    @Override
    public Student mapRow(ResultSet rs, int rowNum) throws SQLException {
        Student student = new Student();
        
        // Use column names that match your database table
        // If your table has columns: id, name, city
        student.setStudentId(rs.getInt("id"));           // maps to studentId
        student.setStudentName(rs.getString("name"));    // maps to studentName  
        student.setStudentAddress(rs.getString("city")); // maps to studentAddress
        
        return student;
    }
}