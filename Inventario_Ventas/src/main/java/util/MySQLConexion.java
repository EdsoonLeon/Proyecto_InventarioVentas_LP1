package util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class MySQLConexion {
	public static Connection getConexion() {
		Connection conexion = null;

		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			String url = "jdbc:mysql://localhost:3306/inventario_ventas?useSSL=false&serverTimezone=UTC";
			String user = "root";
			String pswd = "";
			conexion = DriverManager.getConnection(url, user, pswd);
		} catch (ClassNotFoundException e) {
			System.out.println("Error >> driver no instalado " + e.getMessage());
		} catch (SQLException e) {
			System.out.println("Error de conexión con la BD " + e.getMessage());
		} catch (Exception e) {
			System.out.println("Error general " + e.getMessage());
		}

		return conexion;
	}
}
