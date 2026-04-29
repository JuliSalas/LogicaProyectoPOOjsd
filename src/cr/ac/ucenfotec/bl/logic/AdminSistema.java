package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.Coleccionista;
import cr.ac.ucenfotec.bl.entities.Moderador;
import cr.ac.ucenfotec.bl.entities.ObjetoSubastable;
import cr.ac.ucenfotec.bl.entities.Oferta;
import cr.ac.ucenfotec.bl.entities.OrdenAdjudicacion;
import cr.ac.ucenfotec.bl.entities.Subasta;
import cr.ac.ucenfotec.bl.entities.Usuario;
import cr.ac.ucenfotec.bl.entities.Vendedor;
import cr.ac.ucenfotec.dl.Data;
import cr.ac.ucenfotec.bl.entities.Categoria;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Clase encargada de administrar la lógica principal del sistema de subastas.
 */
public class AdminSistema {

    private static final AdminSistema instancia = new AdminSistema();

    /**
     * Constructor privado.
     */
    private AdminSistema() {
    }

    /**
     * Obtiene la única instancia de AdminSistema.
     */
    public static AdminSistema obtenerInstancia() {

        return instancia;
    }

    /**
     * Verifica si existe al menos un moderador.
     */
    public boolean existeModerador() {

        return Data.existeModerador();
    }

    /**
     * Registra un moderador.
     */
    public String registrarModerador(String nombre, String id, LocalDate fechaNacimiento,
                                     String contrasena, String correo) {
        if (Data.existeModerador()) {
            return "Ya existe un moderador registrado.";
        }

        Moderador moderador = new Moderador(nombre, id, fechaNacimiento, contrasena, correo);

        if (!moderador.esMayorDeEdad()) {
            return "El moderador debe ser mayor de edad.";
        }

        if (!Data.registrarUsuario(moderador)) {
            return "El moderador ya existe.";
        }

        return "Moderador registrado correctamente.";
    }

    /**
     * Registra un vendedor.
     */
    public String registrarVendedor(String nombre, String id, LocalDate fechaNacimiento,
                                    String contrasena, String correo,
                                    double puntuacion, String direccion) {
        Vendedor vendedor = new Vendedor(nombre, id, fechaNacimiento, contrasena, correo, puntuacion, direccion);

        if (!vendedor.esMayorDeEdad()) {
            return "El vendedor debe ser mayor de edad.";
        }

        if (!Data.registrarUsuario(vendedor)) {
            return "El vendedor ya existe.";
        }

        return "Vendedor registrado correctamente.";
    }

    /**
     * Registra un coleccionista.
     */
    public String registrarColeccionista(String nombre, String id, LocalDate fechaNacimiento,
                                         String contrasena, String correo,
                                         double puntuacion, String direccion) {
        Coleccionista coleccionista = new Coleccionista(nombre, id, fechaNacimiento, contrasena, correo, puntuacion, direccion);

        if (!coleccionista.esMayorDeEdad()) {
            return "El coleccionista debe ser mayor de edad.";
        }

        if (!Data.registrarUsuario(coleccionista)) {
            return "El coleccionista ya existe.";
        }

        return "Coleccionista registrado correctamente.";
    }

    /**
     * Inicia sesión buscando un usuario por correo y contraseña.
     */
    public Usuario iniciarSesion(String correo, String contrasena) {
        for (Usuario usuario : Data.getUsuarios()) {
            if (usuario.getCorreoElectronico().equals(correo)
                    && usuario.getContrasena().equals(contrasena)) {
                return usuario;
            }
        }
        return null;
    }

    /**
     * Obtiene la lista de usuarios.
     */
    public ArrayList<Usuario> getUsuarios() {

        return Data.getUsuarios();
    }

    /**
     * Indica si hay usuarios registrados.
     */
    public boolean hayUsuarios() {

        return Data.hayUsuarios();
    }

    /**
     * Obtiene un usuario por índice.
     */
    public Usuario getUsuarioPorIndice(int indice) {

        return Data.getUsuarioPorIndice(indice);
    }

    /**
     * Registra un objeto subastable.
     */
    public String registrarObjeto(String nombre, String descripcion, String estado, LocalDate fechaCompra) {
        ObjetoSubastable objeto = new ObjetoSubastable(nombre, descripcion, estado, fechaCompra);

        if (!Data.registrarObjeto(objeto)) {
            return "El objeto ya existe.";
        }

        return "Objeto registrado correctamente.";
    }

    /**
     * Obtiene la lista de objetos.
     */
    public ArrayList<ObjetoSubastable> getObjetos() {

        return Data.getObjetos();
    }

    /**
     * Indica si hay objetos registrados.
     */
    public boolean hayObjetos() {

        return Data.hayObjetos();
    }

    /**
     * Obtiene un objeto por índice.
     */
    public ObjetoSubastable getObjetoPorIndice(int indice) {

        return Data.getObjetoPorIndice(indice);
    }

    /**
     * Crea una nueva subasta.
     */
    public String crearSubasta(LocalDateTime fechaVencimiento, Usuario creador,
                               double precioMinimo, ArrayList<ObjetoSubastable> objetos) {
        if (creador instanceof Moderador) {
            return "El moderador no puede crear subastas.";
        }

        if (objetos == null || objetos.isEmpty()) {
            return "No se puede crear una subasta sin objetos asociados.";
        }

        if (creador instanceof Coleccionista) {
            Coleccionista coleccionista = (Coleccionista) creador;

            for (ObjetoSubastable objeto : objetos) {
                if (!coleccionista.getObjetosPropios().contains(objeto)) {
                    return "El coleccionista solo puede subastar objetos de su propia colección.";
                }
            }
        }

        Subasta subasta = new Subasta(fechaVencimiento, creador, precioMinimo, "Activa");
        subasta.setObjetosSubastados(objetos);

        if (!Data.registrarSubasta(subasta)) {
            return "La subasta ya existe.";
        }

        return "Subasta creada correctamente.";
    }

    /**
     * Obtiene la lista de subastas.
     */
    public ArrayList<Subasta> getSubastas() {

        return Data.getSubastas();
    }

    /**
     * Indica si hay subastas registradas.
     */
    public boolean haySubastas() {

        return Data.haySubastas();
    }

    /**
     * Obtiene una subasta por índice.
     */
    public Subasta getSubastaPorIndice(int indice) {

        return Data.getSubastaPorIndice(indice);
    }

    /**
     * Crea una oferta en una subasta.
     */
    public String crearOferta(Usuario usuario, double precio, Subasta subasta) {
        if (usuario instanceof Moderador) {
            return "El moderador no puede realizar ofertas.";
        }

        if (usuario instanceof Vendedor) {
            return "El vendedor no puede realizar ofertas.";
        }

        if (subasta.getCreador() instanceof Coleccionista && subasta.getCreador().equals(usuario)) {
            return "El coleccionista creador no puede ofertar en su propia subasta.";
        }

        Oferta oferta = new Oferta(usuario, precio);
        Data.registrarOferta(oferta);
        subasta.agregarOferta(oferta);

        return "Oferta registrada correctamente.";
    }

    /**
     * Obtiene la lista de ofertas.
     */
    public ArrayList<Oferta> getOfertas() {
        return Data.getOfertas();
    }

    /**
     * Indica si hay ofertas registradas.
     */
    public boolean hayOfertas() {
        return Data.hayOfertas();
    }

    /**
     * Crea una orden de adjudicación.
     */
    public void crearOrdenAdjudicacion(String nombreGanador, ArrayList<ObjetoSubastable> objetos, double precioTotal) {
        OrdenAdjudicacion orden = new OrdenAdjudicacion(nombreGanador, LocalDate.now(), precioTotal);
        orden.setDetalleObjetosAdjudicados(objetos);
        Data.registrarOrden(orden);
    }

    /**
     * Obtiene la lista de órdenes.
     */
    public ArrayList<OrdenAdjudicacion> getOrdenes() {
        return Data.getOrdenes();
    }

    public String modificarUsuario(String id, String nuevoNombre, String nuevoCorreo) {
        if (Data.modificarUsuario(id, nuevoNombre, nuevoCorreo)) {
            return "Usuario modificado correctamente.";
        }

        return "No se encontró el usuario.";
    }

    public String activarUsuario(String id) {
        if (Data.activarUsuario(id)) {
            return "Usuario activado correctamente.";
        }

        return "No se encontró el usuario.";
    }

    public String inactivarUsuario(String id) {
        if (Data.inactivarUsuario(id)) {
            return "Usuario inactivado correctamente.";
        }

        return "No se encontró el usuario.";
    }

    public String crearCategoria(String nombre, String descripcion) {
        Categoria categoria = new Categoria(nombre, descripcion);

        if (!Data.registrarCategoria(categoria)) {
            return "La categoría ya existe.";
        }

        return "Categoría registrada correctamente.";
    }

    public ArrayList<Categoria> getCategorias() {
        return Data.getCategorias();
    }

    public String seleccionarColeccionistaComoModerador(Coleccionista coleccionista) {
        if (coleccionista == null) {
            return "Debe seleccionar un coleccionista válido.";
        }

        coleccionista.asignarComoModerador();
        return "Coleccionista asignado como moderador correctamente.";
    }

    public String cerrarSubasta(Subasta subasta) {
        if (subasta == null) {
            return "Debe seleccionar una subasta válida.";
        }

        subasta.cerrarSubasta();
        subasta.asignarGanador();

        if (subasta.getGanador() == null) {
            return "Subasta cerrada, pero no hay ganador porque no existen ofertas.";
        }

        return "Subasta cerrada correctamente. Ganador: " + subasta.getGanador().getNombreCompleto();
    }

    public String aceptarAdjudicacion(Subasta subasta) {
        if (subasta == null) {
            return "Debe seleccionar una subasta válida.";
        }

        if (subasta.getGanador() == null) {
            return "No se puede aceptar la adjudicación porque no hay ganador.";
        }

        subasta.aceptarAdjudicacion();
        generarOrdenCompra(subasta);

        return "Adjudicación aceptada y orden de compra generada.";
    }

    public String generarOrdenCompra(Subasta subasta) {
        if (subasta == null || subasta.getGanador() == null) {
            return "No se puede generar la orden.";
        }

        Oferta ofertaMayor = subasta.getOfertaMayor();

        if (ofertaMayor == null) {
            return "No hay oferta ganadora.";
        }

        OrdenAdjudicacion orden = new OrdenAdjudicacion(
                subasta.getGanador().getNombreCompleto(),
                LocalDate.now(),
                ofertaMayor.getPrecioOfertado()
        );

        for (ObjetoSubastable objeto : subasta.getObjetosSubastados()) {
            orden.agregarObjeto(objeto);
        }

        Data.registrarOrden(orden);

        return "Orden generada correctamente.";
    }

    /**
     * Cierra una subasta usando su índice dentro de la lista.
     *
     * @param indice índice de la subasta.
     * @return mensaje con el resultado de la operación.
     */
    public String cerrarSubasta(int indice) {
        Subasta subasta = Data.getSubastaPorIndice(indice);

        if (subasta == null) {
            return "No se encontró la subasta.";
        }

        return cerrarSubasta(subasta);
    }

    /**
     * Lista las subastas relacionadas con un usuario según su identificación.
     *
     * @param idUsuario identificación del usuario.
     * @return texto con las subastas relacionadas con el usuario.
     */
    public String listarMisSubastas(String idUsuario) {
        Usuario usuario = Data.buscarUsuarioPorId(idUsuario);

        if (usuario == null) {
            return "No se encontró el usuario.";
        }

        ArrayList<Subasta> misSubastas = listarMisSubastas(usuario);

        if (misSubastas.isEmpty()) {
            return "El usuario no tiene subastas relacionadas.";
        }

        String resultado = "";

        for (int i = 0; i < misSubastas.size(); i++) {
            resultado += i + ". " + misSubastas.get(i) + "\n";
        }

        return resultado;
    }

    public ArrayList<Subasta> listarMisSubastas(Usuario usuario) {
        ArrayList<Subasta> misSubastas = new ArrayList<>();

        for (Subasta subasta : Data.getSubastas()) {
            if (subasta.getCreador().equals(usuario)) {
                misSubastas.add(subasta);
            } else {
                for (Oferta oferta : subasta.getListaOfertas()) {
                    if (oferta.getOferente().equals(usuario)) {
                        misSubastas.add(subasta);
                        break;
                    }
                }
            }
        }

        return misSubastas;
    }

    /**
     * Compara por referencia con un equals.
     */

    @Override
    public boolean equals(Object obj) {

        return this == obj;
    }
}