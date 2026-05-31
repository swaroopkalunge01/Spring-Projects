package StudentDao;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;
import SimpleJDBC.Student;

@Component("studentdao")
public class StudentDaoimpl {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public int insert(Student student) {
        String query = "INSERT INTO student5(id, name, city) VALUES (?, ?, ?)";
        int r = this.jdbcTemplate.update(query, student.getStudentId(), student.getStudentName(), student.getStudentAddress());
        return r;
    }

    public int change(Student student) {
        String query = "UPDATE student5 SET name=?, city=? WHERE id=?";
        int r = this.jdbcTemplate.update(query, student.getStudentName(), student.getStudentAddress(), student.getStudentId());
        return r;
    }

    public int delete(int studentId) {
        String query = "DELETE FROM student5 WHERE id=?";
        int r = this.jdbcTemplate.update(query, studentId);
        return r;
    }

    public Student getStudent(int studentId) {
        String query = "SELECT * FROM student5 WHERE id=?";
        RowMapper<Student> rowMapper = new RowMapperImpl();
        Student student = this.jdbcTemplate.queryForObject(query, rowMapper, studentId);
        return student;
    }

    public List<Student> getAllStudents() {
        String query = "SELECT * FROM student5";
        List<Student> students = this.jdbcTemplate.query(query, new RowMapperImpl());
        return students;
    }

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }
}