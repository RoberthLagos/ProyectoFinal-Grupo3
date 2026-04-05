package com.control.BaseDeDatos;
import com.control.model.Empleado;
import com.control.model.Marcacion;
import com.control.model.Puesto;
import com.control.model.Usuario;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class BaseDeDatos {

    private Connection conexion;

    public BaseDeDatos() {
        this.conexion = null;
    }

    private PreparedStatement conectar(String sql) {
        PreparedStatement ps = null;

        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");

            if (conexion != null) {
                conexion.close();
            }

            conexion = DriverManager.getConnection(
                    "jdbc:ucanaccess://C:\\Users\\jesus\\Documents\\GitHub\\ProyectoFinal-Grupo3\\bd\\DatabasePF.accdb"
            );

            ps = conexion.prepareStatement(sql);

        } catch (Exception e) {
            System.out.println("Error al conectar con la base de datos");
            System.out.println(e.getMessage());
        }

        return ps;
    }

    // LOGIN
    public Usuario validarLogin(String username, String password) {
        Usuario usuario = null;

        try {
            PreparedStatement ps = conectar("SELECT * FROM usuario WHERE username=? AND [password]=? AND activo=true");
            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                usuario = new Usuario();
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setUsername(rs.getString("username"));
                usuario.setPassword(rs.getString("password"));
                usuario.setRol(rs.getString("rol"));
                usuario.setActivo(rs.getBoolean("activo"));

                Object idEmpleado = rs.getObject("id_empleado");
                if (idEmpleado != null) {
                    usuario.setIdEmpleado(rs.getInt("id_empleado"));
                }
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al validar login");
            System.out.println(e.getMessage());
        }

        return usuario;
    }

    // PUESTOS
    public List<Puesto> listarPuestos() {
        List<Puesto> lista = new ArrayList<>();

        try {
            PreparedStatement ps = conectar("SELECT * FROM puesto ORDER BY nombre");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Puesto p = new Puesto();
                p.setIdPuesto(rs.getInt("id_puesto"));
                p.setNombre(rs.getString("nombre"));
                p.setActivo(rs.getBoolean("activo"));
                p.setCreatedAt(rs.getTimestamp("created_at"));
                p.setUpdatedAt(rs.getTimestamp("updated_at"));
                lista.add(p);
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al consultar puestos");
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public boolean insertarPuesto(Puesto puesto) {
        boolean guardo = false;

        try {
            PreparedStatement ps = conectar("INSERT INTO puesto (nombre, activo, created_at, updated_at) VALUES (?, ?, ?, ?)");

            Timestamp fecha = new Timestamp(System.currentTimeMillis());

            ps.setString(1, puesto.getNombre());
            ps.setBoolean(2, puesto.getActivo() != null ? puesto.getActivo() : true);
            ps.setTimestamp(3, fecha);
            ps.setTimestamp(4, fecha);

            guardo = ps.executeUpdate() > 0;
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al insertar puesto");
            System.out.println(e.getMessage());
        }

        return guardo;
    }

    public boolean actualizarPuesto(Puesto puesto) {
        boolean actualizo = false;

        try {
            PreparedStatement ps = conectar("UPDATE puesto SET nombre=?, activo=?, updated_at=? WHERE id_puesto=?");

            ps.setString(1, puesto.getNombre());
            ps.setBoolean(2, puesto.getActivo() != null ? puesto.getActivo() : true);
            ps.setTimestamp(3, new Timestamp(System.currentTimeMillis()));
            ps.setInt(4, puesto.getIdPuesto());

            actualizo = ps.executeUpdate() > 0;
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al actualizar puesto");
            System.out.println(e.getMessage());
        }

        return actualizo;
    }

    public boolean eliminarPuesto(int idPuesto) {
        boolean elimino = false;

        try {
            PreparedStatement ps = conectar("DELETE FROM puesto WHERE id_puesto=?");
            ps.setInt(1, idPuesto);

            elimino = ps.executeUpdate() > 0;
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al eliminar puesto");
            System.out.println(e.getMessage());
        }

        return elimino;
    }

    // EMPLEADOS
    public List<Empleado> listarEmpleados() {
        List<Empleado> lista = new ArrayList<>();

        try {
            PreparedStatement ps = conectar("SELECT * FROM empleado ORDER BY nombre, apellido");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Empleado emp = new Empleado();
                emp.setIdEmpleado(rs.getInt("id_empleado"));
                emp.setNombre(rs.getString("nombre"));
                emp.setApellido(rs.getString("apellido"));
                emp.setEmail(rs.getString("email"));
                emp.setTelefono(rs.getString("telefono"));
                emp.setFechaContrato(rs.getTimestamp("fecha_contrato"));

                Object idPuesto = rs.getObject("id_puesto");
                if (idPuesto != null) {
                    emp.setIdPuesto(rs.getInt("id_puesto"));
                }

                emp.setActivo(rs.getBoolean("activo"));
                emp.setCreatedAt(rs.getTimestamp("created_at"));
                emp.setUpdatedAt(rs.getTimestamp("updated_at"));

                lista.add(emp);
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al consultar empleados");
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public boolean insertarEmpleado(Empleado emp) {
        boolean guardo = false;

        try {
            PreparedStatement ps = conectar("INSERT INTO empleado (nombre, apellido, email, telefono, fecha_contrato, id_puesto, activo, created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)");

            Timestamp fecha = new Timestamp(System.currentTimeMillis());

            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getApellido());
            ps.setString(3, emp.getEmail());
            ps.setString(4, emp.getTelefono());

            if (emp.getFechaContrato() != null) {
                ps.setTimestamp(5, new Timestamp(emp.getFechaContrato().getTime()));
            } else {
                ps.setNull(5, Types.TIMESTAMP);
            }

            if (emp.getIdPuesto() != null) {
                ps.setInt(6, emp.getIdPuesto());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            ps.setBoolean(7, emp.getActivo() != null ? emp.getActivo() : true);
            ps.setTimestamp(8, fecha);
            ps.setTimestamp(9, fecha);

            guardo = ps.executeUpdate() > 0;
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al insertar empleado");
            System.out.println(e.getMessage());
        }

        return guardo;
    }

    public boolean actualizarEmpleado(Empleado emp) {
        boolean actualizo = false;

        try {
            PreparedStatement ps = conectar("UPDATE empleado SET nombre=?, apellido=?, email=?, telefono=?, fecha_contrato=?, id_puesto=?, activo=?, updated_at=? WHERE id_empleado=?");

            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getApellido());
            ps.setString(3, emp.getEmail());
            ps.setString(4, emp.getTelefono());

            if (emp.getFechaContrato() != null) {
                ps.setTimestamp(5, new Timestamp(emp.getFechaContrato().getTime()));
            } else {
                ps.setNull(5, Types.TIMESTAMP);
            }

            if (emp.getIdPuesto() != null) {
                ps.setInt(6, emp.getIdPuesto());
            } else {
                ps.setNull(6, Types.INTEGER);
            }

            ps.setBoolean(7, emp.getActivo() != null ? emp.getActivo() : true);
            ps.setTimestamp(8, new Timestamp(System.currentTimeMillis()));
            ps.setInt(9, emp.getIdEmpleado());

            actualizo = ps.executeUpdate() > 0;
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al actualizar empleado");
            System.out.println(e.getMessage());
        }

        return actualizo;
    }

    public boolean eliminarEmpleado(int idEmpleado) {
        boolean elimino = false;

        try {
            PreparedStatement ps = conectar("DELETE FROM empleado WHERE id_empleado=?");
            ps.setInt(1, idEmpleado);

            elimino = ps.executeUpdate() > 0;
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al eliminar empleado");
            System.out.println(e.getMessage());
        }

        return elimino;
    }

    // USUARIOS
    public List<Usuario> listarUsuarios() {
        List<Usuario> lista = new ArrayList<>();

        try {
            PreparedStatement ps = conectar("SELECT * FROM usuario ORDER BY username");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Usuario u = new Usuario();
                u.setIdUsuario(rs.getInt("id_usuario"));
                u.setUsername(rs.getString("username"));
                u.setPassword(rs.getString("password"));
                u.setRol(rs.getString("rol"));
                u.setActivo(rs.getBoolean("activo"));

                Object idEmpleado = rs.getObject("id_empleado");
                if (idEmpleado != null) {
                    u.setIdEmpleado(rs.getInt("id_empleado"));
                }

                u.setCreatedAt(rs.getTimestamp("created_at"));
                u.setUpdatedAt(rs.getTimestamp("updated_at"));

                lista.add(u);
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al consultar usuarios");
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public boolean insertarUsuario(Usuario usuario) {
        boolean guardo = false;

        try {
            PreparedStatement ps = conectar("INSERT INTO usuario (username, [password], rol, activo, id_empleado, created_at, updated_at) VALUES (?, ?, ?, ?, ?, ?, ?)");

            Timestamp fecha = new Timestamp(System.currentTimeMillis());

            ps.setString(1, usuario.getUsername());
            ps.setString(2, usuario.getPassword());
            ps.setString(3, usuario.getRol());
            ps.setBoolean(4, usuario.getActivo() != null ? usuario.getActivo() : true);

            if (usuario.getIdEmpleado() != null) {
                ps.setInt(5, usuario.getIdEmpleado());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            ps.setTimestamp(6, fecha);
            ps.setTimestamp(7, fecha);

            guardo = ps.executeUpdate() > 0;
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al insertar usuario");
            System.out.println(e.getMessage());
        }

        return guardo;
    }

    public boolean actualizarUsuario(Usuario usuario) {
        boolean actualizo = false;

        try {
            PreparedStatement ps = conectar("UPDATE usuario SET username=?, [password]=?, rol=?, activo=?, id_empleado=?, updated_at=? WHERE id_usuario=?");

            ps.setString(1, usuario.getUsername());
            ps.setString(2, usuario.getPassword());
            ps.setString(3, usuario.getRol());
            ps.setBoolean(4, usuario.getActivo() != null ? usuario.getActivo() : true);

            if (usuario.getIdEmpleado() != null) {
                ps.setInt(5, usuario.getIdEmpleado());
            } else {
                ps.setNull(5, Types.INTEGER);
            }

            ps.setTimestamp(6, new Timestamp(System.currentTimeMillis()));
            ps.setInt(7, usuario.getIdUsuario());

            actualizo = ps.executeUpdate() > 0;
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al actualizar usuario");
            System.out.println(e.getMessage());
        }

        return actualizo;
    }

    public boolean eliminarUsuario(int idUsuario) {
        boolean elimino = false;

        try {
            PreparedStatement ps = conectar("DELETE FROM usuario WHERE id_usuario=?");
            ps.setInt(1, idUsuario);

            elimino = ps.executeUpdate() > 0;
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al eliminar usuario");
            System.out.println(e.getMessage());
        }

        return elimino;
    }

    // MARCACIONES
    public List<Marcacion> listarMarcaciones() {
        List<Marcacion> lista = new ArrayList<>();

        try {
            PreparedStatement ps = conectar("SELECT * FROM marcacion ORDER BY fecha_hora DESC");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Marcacion m = new Marcacion();
                m.setIdMarcacion(rs.getInt("id_marcacion"));
                m.setFechaHora(rs.getTimestamp("fecha_hora"));
                m.setTipo(rs.getString("tipo"));
                m.setIdEmpleado(rs.getInt("id_empleado"));
                m.setObservacion(rs.getString("observacion"));
                m.setCreatedAt(rs.getTimestamp("created_at"));

                lista.add(m);
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al consultar marcaciones");
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public List<Marcacion> listarMarcacionesPorEmpleado(int idEmpleado) {
        List<Marcacion> lista = new ArrayList<>();

        try {
            PreparedStatement ps = conectar(
                    "SELECT * FROM marcacion WHERE id_empleado=? ORDER BY fecha_hora DESC"
            );
            ps.setInt(1, idEmpleado);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Marcacion m = new Marcacion();
                m.setIdMarcacion(rs.getInt("id_marcacion"));
                m.setFechaHora(rs.getTimestamp("fecha_hora"));
                m.setTipo(rs.getString("tipo"));
                m.setIdEmpleado(rs.getInt("id_empleado"));
                m.setObservacion(rs.getString("observacion"));
                m.setCreatedAt(rs.getTimestamp("created_at"));
                lista.add(m);
            }

            rs.close();
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al consultar marcaciones por empleado");
            System.out.println(e.getMessage());
        }

        return lista;
    }

    public boolean insertarMarcacion(Marcacion marcacion) {
        boolean guardo = false;

        try {
            PreparedStatement ps = conectar("INSERT INTO marcacion (fecha_hora, tipo, id_empleado, observacion, created_at) VALUES (?, ?, ?, ?, ?)");

            if (marcacion.getFechaHora() != null) {
                ps.setTimestamp(1, new Timestamp(marcacion.getFechaHora().getTime()));
            } else {
                ps.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
            }

            ps.setString(2, marcacion.getTipo());
            ps.setInt(3, marcacion.getIdEmpleado());
            ps.setString(4, marcacion.getObservacion());
            ps.setTimestamp(5, new Timestamp(System.currentTimeMillis()));

            guardo = ps.executeUpdate() > 0;
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al insertar marcacion");
            System.out.println(e.getMessage());
        }

        return guardo;
    }

    public boolean actualizarMarcacion(Marcacion marcacion) {
        boolean actualizo = false;

        try {
            PreparedStatement ps = conectar("UPDATE marcacion SET fecha_hora=?, tipo=?, id_empleado=?, observacion=? WHERE id_marcacion=?");

            if (marcacion.getFechaHora() != null) {
                ps.setTimestamp(1, new Timestamp(marcacion.getFechaHora().getTime()));
            } else {
                ps.setTimestamp(1, new Timestamp(System.currentTimeMillis()));
            }

            ps.setString(2, marcacion.getTipo());
            ps.setInt(3, marcacion.getIdEmpleado());
            ps.setString(4, marcacion.getObservacion());
            ps.setInt(5, marcacion.getIdMarcacion());

            actualizo = ps.executeUpdate() > 0;
            ps.close();

        } catch (Exception e) {
            System.out.println("Error al actualizar marcacion");
            System.out.println(e.getMessage());
        }

        return actualizo;
    }

    public boolean eliminarMarcacion(int idMarcacion) {
        boolean elimino = false;

        try {
            PreparedStatement ps = conectar("DELETE FROM marcacion WHERE id_marcacion=?");
            ps.setInt(1, idMarcacion);

            elimino = ps.executeUpdate() > 0;
            ps.close();
            

        } catch (Exception e) {
            System.out.println("Error al eliminar marcacion");
            System.out.println(e.getMessage());
        }

        return elimino;
    }
}