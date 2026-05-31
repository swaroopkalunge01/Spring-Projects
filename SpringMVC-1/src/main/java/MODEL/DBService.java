package MODEL;

import java.sql.Connection;
import java.sql.SQLException;

public interface DBService {
	Connection getConnection()throws SQLException,ClassNotFoundException;
}
