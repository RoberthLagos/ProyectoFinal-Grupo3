package com.control.BaseDeDatos;
import com.control.model.Empleado;
import com.control.model.Usuario;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class BaseDeDatos {

    private Connection conexionBD;

    public BaseDeDatos() {
        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");

            conexionBD = DriverManager.getConnection(
                    "jdbc:ucanaccess://C:\\Users\\jesus\\Documents\\GitHub\\ProyectoFinal-Grupo3\\bd\\DatabasePF.accdb"
            );

            System.out.println("Conectado a Access");

        } catch (Exception e) {
            System.out.println("Error conexión:");
            e.printStackTrace();
        }
    }

    public PreparedStatement conectar(String sql) {
        try {
            return conexionBD.prepareStatement(sql);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public ResultSet consultar(PreparedStatement ps) {
        try {
            return ps.executeQuery();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean insertar(PreparedStatement ps) {
        try {
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean actualizar(PreparedStatement ps) {
        try {
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean eliminar(PreparedStatement ps) {
        try {
            return ps.executeUpdate() > 0;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public void cerrarConexion() {
        try {
            if (conexionBD != null) {
                conexionBD.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // =========================
    // LOGIN
    // =========================
    public Usuario validarLogin(String username, String password) {
        Usuario usuario = null;

        try {
            String sql = "SELECT * FROM usuario WHERE username=? AND password=?";
            PreparedStatement ps = conectar(sql);

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = consultar(ps);

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setUsername(rs.getString("username"));
                usuario.setPassword(rs.getString("password"));
                usuario.setRol(rs.getString("rol"));
                usuario.setActivo(rs.getBoolean("activo"));
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return usuario;
    }

    // =========================
    // LISTAR
    // =========================
    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();

        try {
            String sql = "SELECT * FROM usuario";
            PreparedStatement ps = conectar(sql);
            ResultSet rs = consultar(ps);

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setIdUsuario(rs.getInt("id_usuario"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRol(rs.getString("rol"));
                u.setActivo(rs.getBoolean("activo"));

                lista.add(u);
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            e.printStackTrace();
        }

        return lista;
    }

    // =========================
    // INSERTAR
    // =========================
    public boolean insertarUsuario(Usuario u) {
        try {
            String sql = "INSERT INTO usuario (username, password, rol, activo) VALUES (?, ?, ?, ?)";

            PreparedStatement ps = conectar(sql);
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getRol());
            ps.setBoolean(4, u.isActivo());

            return insertar(ps);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // =========================
    // ACTUALIZAR
    // =========================
    public boolean actualizarUsuario(Usuario u) {
        try {
            String sql = "UPDATE usuario SET username=?, password=?, rol=?, activo=? WHERE id_usuario=?";

            PreparedStatement ps = conectar(sql);
            ps.setString(1, u.getUsername());
            ps.setString(2, u.getPassword());
            ps.setString(3, u.getRol());
            ps.setBoolean(4, u.isActivo());
            ps.setInt(5, u.getIdUsuario());

            return actualizar(ps);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }


    // ELIMINAR

    public boolean eliminarUsuario(int id) {
        try {
            String sql = "DELETE FROM usuario WHERE id_usuario=?";

            PreparedStatement ps = conectar(sql);
            ps.setInt(1, id);

            return eliminar(ps);

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}