package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {
	private static final String URL = "jdbc:mysql://localhost:3306/aula_backend";
	private static final String USUARIO = "root";
	private static final String SENHA = "Aluno@123";
	
	public static Connection abrir() throws SQLException {
		return DriverManager.getConnection(URL, USUARIO, SENHA);
	}
}
