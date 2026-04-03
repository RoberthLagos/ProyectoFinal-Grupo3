@Named
@SessionScoped
public class UsuarioController implements Serializable {

    private Usuario usuario;

    @Inject
    private UsuarioDAO usuarioDAO; // después lo haces

    public void cargarUsuario(int id) {
        usuario = usuarioDAO.buscarPorId(id);
    }

    public Usuario getUsuario() {
        return usuario;
    }
}