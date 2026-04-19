package db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class oooodbdelete {
		private String driver = "oracle.jdbc.driver.OracleDriver";
		private String url    = "jdbc:oracle:thin:@127.0.0.1:1521:xe";
		private String dbuid  = "sky";
		private String dbpwd  = "1234";
		
		//회원삭제
		public int deleteUser(String username) throws ClassNotFoundException, SQLException {
			Class.forName(driver);
			Connection conn = DriverManager.getConnection(url, dbuid, dbpwd);
			String sql  = "";
			       sql += "DELETE FROM tuser WHERE username = ? ";
			       
			PreparedStatement pstmt = conn.prepareStatement(sql);
			pstmt.setString(1, username);
			
			int aftcnt = pstmt.executeUpdate();
			
			pstmt.close();
			conn.close();
			
			return aftcnt;

	}
	
}
