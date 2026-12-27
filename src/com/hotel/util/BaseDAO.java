package com.hotel.util;

import java.sql.*;

public class BaseDAO {

	private Connection conn;

	private PreparedStatement ps;

	private ResultSet rs;
	private static final String USERNAME = envOrDefault("DB_USERNAME", "root");

	private static final String PASSWORD = System.getenv("DB_PASSWORD");

	private static final String DRIVER = "com.mysql.cj.jdbc.Driver";

	private static final String URL = envOrDefault("DB_URL",
			"jdbc:mysql://localhost:3306/myhotel?useUnicode=true&characterEncoding=utf8");

	private static String envOrDefault(String name, String defaultValue) {
		String value = System.getenv(name);
		return (value == null || value.isEmpty()) ? defaultValue : value;
	}

	static {
		try {
			Class.forName(DRIVER);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static Connection getConn() {
		Connection conn = null;
		if (PASSWORD == null || PASSWORD.isEmpty()) {
			throw new IllegalStateException("DB_PASSWORD environment variable is not set");
		}
		try {
			conn = DriverManager.getConnection(URL, USERNAME, PASSWORD);
		} catch (Exception e) {
			e.printStackTrace();
		}
		return conn;
	}

	public static void close(ResultSet rs, PreparedStatement pstmt, Connection conn) {
//		try{
//			if(rs != null && !rs.isClosed()){
//				rs.close();
//			}
//			if(pstmt != null && !pstmt.isClosed()){
//				pstmt.close();
//			}
//			if(conn != null && !conn.isClosed()){
//				conn.close();
//			}
//		}catch(Exception e){
//			e.printStackTrace();
//		}
	}

	protected void closeAll() {
		try {
			if (null != rs) {
				rs.close();
			}
			if (null != ps) {
				ps.close();
			}
			if (null != conn) {
				conn.close();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	protected ResultSet getQuery(String sql, Object[] obj) {
		try {
			ps = getConn().prepareStatement(sql);
			if (null != obj && obj.length > 0) {
				for (int i = 0; i < obj.length; i++) {
					ps.setObject(i + 1, obj[i]);
				}
			}
			rs = ps.executeQuery();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return rs;
	}

	protected int update(String sql, Object[] obj) {
		int count = 0;
		try {
			ps = getConn().prepareStatement(sql);
			if (null != obj && obj.length > 0) {
				for (int i = 0; i < obj.length; i++) {
					ps.setObject(i + 1, obj[i]);
				}
			}
			count = ps.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} finally {
			closeAll();
		}
		return count;
	}
}
