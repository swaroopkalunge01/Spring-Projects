package com.springjdbc.Dao.StudentDao;
import java.sql.ResultSet;
import java.sql.SQLException;
import org.springframework.jdbc.core.RowMapper;
import com.springjdbcentities.Student;

public class jdbcConfig implements RowMapper<Student> {

	public Student mapRow(ResultSet rs, int rowNum) throws SQLException {

		Student student=new Student();

		student.setId(rs.getInt(1));

		student.setName(rs.getString(2));

		student.setCity(rs.getString(3));

		return student;
	}
}