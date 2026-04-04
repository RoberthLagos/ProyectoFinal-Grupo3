package com.control.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class BaseDeDatos {

    private Connection conexionBD;

    public BaseDeDatos() {
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");
            conexionBD = DriverManager.getConnection(
                    "jdbc:ucanaccess://C:\\Users\\jesus\\Documents\\GitHub\\ProyectoFinal-Grupo3\\bd\\DatabasePF.accdb"
            );
            System.out.println("Conexión exitosa a la base de datos Access.");
        } catch (Exception e) {
            System.out.println("Error al conectar a la base de datos:");
            System.out.println(e.getMessage());
        }
    }

    public PreparedStatement conectar(String sql) {
        try {
            if (conexionBD != null) {
                return conexionBD.prepareStatement(sql);
            }
        } catch (Exception e) {
            System.out.println("Error al preparar la sentencia SQL:");
            System.out.println(e.getMessage());
        }
        return null;
    }

    public ResultSet consultar(PreparedStatement ps) {
        try {
            return ps.executeQuery();
        } catch (Exception e) {
            System.out.println("Error al consultar datos:");
            System.out.println(e.getMessage());
        }
        return null;
    }

    public boolean insertar(PreparedStatement ps) {
        try {
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al insertar datos:");
            System.out.println(e.getMessage());
        }
        return false;
    }

    public boolean actualizar(PreparedStatement ps) {
        try {
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al actualizar datos:");
            System.out.println(e.getMessage());
        }
        return false;
    }

    public boolean eliminar(PreparedStatement ps) {
        try {
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            System.out.println("Error al eliminar datos:");
            System.out.println(e.getMessage());
        }
        return false;
    }

    public void cerrarConexion() {
        try {
            if (conexionBD != null && !conexionBD.isClosed()) {
                conexionBD.close();
                System.out.println("Conexión cerrada.");
            }
        } catch (Exception e) {
            System.out.println("Error al cerrar la conexión:");
            System.out.println(e.getMessage());
        }
    }
}
