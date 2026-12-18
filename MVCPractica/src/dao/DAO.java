package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.time.LocalDate;
import java.util.ArrayList;

import enums.TipoEstudio;
import modelo.Persona;

public class DAO {
	private String user = "root";
	private String psw = "123456";
	private String path = "jdbc:mysql://localhost:3306/tpfinalpoo";

	public Connection conectar() {
		Connection conexion = null;
		try {
			conexion = DriverManager.getConnection(path, user, psw);
			Statement stmt = conexion.createStatement();
			System.out.println("Se conectó");
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return conexion;
	}
	
	public void agregarPersonaPorParametro(Persona p)  {
		Connection c = null;
		int filas = 0;
		String SQL = "INSERT INTO personas(nombre, nacimiento, dni, hijoas) VALUES (?,?,?,?);";
		try {
			c = conectar();
			PreparedStatement stmt = c.prepareStatement(SQL);
			stmt.setString(1,  p.getNombre());
			stmt.setDate(2, java.sql.Date.valueOf(p.getNacimiento()));
			stmt.setString(3, p.getDni());
			stmt.setBoolean(4, p.getTieneHijoas());
			stmt.executeUpdate();
			System.out.println("entró");
		}catch(SQLException e) {
			e.printStackTrace();
			System.out.println("entró al catch");
		} finally {
			try {
				c.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}
		}
	}
	
	public void actualizar(Persona p) {

	    Connection c = null;

	    String sql = "UPDATE personas SET nombre = ?, nacimiento = ?, idestudio = ?, hijoas = ? WHERE dni = ?";

	    try {
	        c = conectar();

	        int idEstudio = 0;

	        if (p.getTipoEstudio() == TipoEstudio.SECUNDARIO_INCOMPLETO) {
	            idEstudio = 1;
	        } else if (p.getTipoEstudio() == TipoEstudio.SECUNDARIO_COMPLETO) {
	            idEstudio = 2;
	        } else if (p.getTipoEstudio() == TipoEstudio.TERCIARIO_NO_UNIVERSITARIO) {
	            idEstudio = 3;
	        } else if (p.getTipoEstudio() == TipoEstudio.UNIVERSIDAD_INCOMPLETA) {
	            idEstudio = 4;
	        } else if (p.getTipoEstudio() == TipoEstudio.UNIVERSIDAD_COMPLETA) {
	            idEstudio = 5;
	        }

	        PreparedStatement stmt = c.prepareStatement(sql);

	        stmt.setString(1, p.getNombre());
	        stmt.setDate(2, java.sql.Date.valueOf(p.getNacimiento()));
	        stmt.setInt(3, idEstudio);
	        stmt.setBoolean(4, p.getTieneHijoas());
	        stmt.setString(5, p.getDni());

	        stmt.executeUpdate();

	        System.out.println("Se modificó correctamente");

	    } catch (SQLException e) {
	        e.printStackTrace();

	    } finally {
	        try {
	            if (c != null) {
	                c.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }
	}

	public void eliminarPorParametro (String dni) {
		Connection c = null;
		String SQL = "DELETE from personas WHERE dni = ?";
		try {
			c = conectar();
			PreparedStatement stmt = c.prepareStatement(SQL);
			stmt.setString(1,dni);
			stmt.executeUpdate();
			System.out.println("Se elimino el registro con exito");
		} catch (SQLException e) {
			e.printStackTrace();

		} finally {
			try {
				c.close();
			} catch (SQLException e) {
				e.printStackTrace();
			}

		}
	}
	
	public ArrayList<Persona> consultar() {

	    Connection c = null;
	    String sql = "SELECT * FROM personas";
	    ArrayList<Persona> solucion = new ArrayList<>();

	    try {
	        c = conectar();

	        Statement stmt = c.createStatement();
	        ResultSet rs = stmt.executeQuery(sql);

	        while (rs.next()) {
	            String nombre = rs.getString("nombre");
	            LocalDate nacimiento = rs.getDate("nacimiento").toLocalDate();
	            String dni = rs.getString("dni");
	            Boolean tieneHijoas = rs.getBoolean("hijoas");

	            Persona p = new Persona(nombre, nacimiento, dni, tieneHijoas, null);
	            solucion.add(p);
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();

	    } finally {
	        try {
	            if (c != null) {
	                c.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }


	    return solucion;
	}

	
	public ArrayList<String> consultarDni() {

	    ArrayList<String> listaDni = new ArrayList<>();
	    Connection c = null;

	    String sql = "SELECT dni FROM personas";

	    try {
	        c = conectar();

	        Statement stmt = c.createStatement();
	        ResultSet rs = stmt.executeQuery(sql);

	        while (rs.next()) {
	            listaDni.add(rs.getString("dni"));
	        }

	    } catch (SQLException e) {
	        e.printStackTrace();

	    } finally {
	        try {
	            if (c != null) {
	                c.close();
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	    }

	    return listaDni;
	}
	
	
	

}