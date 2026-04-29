package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.Moderador;
import cr.ac.ucenfotec.bl.entities.ObjetoSubastable;
import cr.ac.ucenfotec.bl.entities.Oferta;
import cr.ac.ucenfotec.bl.entities.OrdenAdjudicacion;
import cr.ac.ucenfotec.bl.entities.Subasta;
import cr.ac.ucenfotec.bl.entities.Usuario;
import cr.ac.ucenfotec.bl.entities.Categoria;

import java.util.ArrayList;

/**
 * Clase encargada de almacenar en memoria la informacion del sistema.
 * Utiliza listas para guardar usuarios, objetos, subastas, ofertas y ordenes.
 */
public class Data {

    private static final ArrayList<Usuario> usuarios = new ArrayList<>();
    private static final ArrayList<Subasta> subastas = new ArrayList<>();
    private static final ArrayList<Oferta> ofertas = new ArrayList<>();
    private static final ArrayList<ObjetoSubastable> objetos = new ArrayList<>();
    private static final ArrayList<OrdenAdjudicacion> ordenes = new ArrayList<>();
    private static final ArrayList<Categoria> categorias = new ArrayList<>();

    /**
     * Constructor privado para evitar instancia.
     */
    private Data() {
    }

    /**
     * Registra un usuario si no existe previamente.
     */
    public static boolean registrarUsuario(Usuario usuario) {
        if (usuario == null || existeUsuario(usuario)) {
            return false;
        }
        usuarios.add(usuario);
        return true;
    }

    /**
     * Indica si un usuario ya existe en la lista.
     */
    public static boolean existeUsuario(Usuario usuario) {
        return usuarios.contains(usuario);
    }

    /**
     * Indica si existe un moderador registrado.
     */
    public static boolean existeModerador() {
        for (Usuario usuario : usuarios) {
            if (usuario instanceof Moderador) {
                return true;
            }
        }
        return false;
    }

    /**
     * Obtiene todos los usuarios registrados.
     */
    public static ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    /**
     * Indica si hay usuarios registrados.
     */
    public static boolean hayUsuarios() {
        return !usuarios.isEmpty();
    }

    /**
     * Obtiene un usuario por índice.
     */
    public static Usuario getUsuarioPorIndice(int indice) {
        if (indice < 0 || indice >= usuarios.size()) {
            return null;
        }
        return usuarios.get(indice);
    }

    /**
     * Registra un objeto subastable si no existe previamente.
     */
    public static boolean registrarObjeto(ObjetoSubastable objeto) {
        if (objeto == null || existeObjeto(objeto)) {
            return false;
        }
        objetos.add(objeto);
        return true;
    }

    /**
     * Indica si un objeto ya existe en la lista.
     */
    public static boolean existeObjeto(ObjetoSubastable objeto) {

        return objetos.contains(objeto);
    }

    /**
     * Obtiene todos los objetos registrados.
     */
    public static ArrayList<ObjetoSubastable> getObjetos() {

        return objetos;
    }

    /**
     * Indica si hay objetos registrados.
     */
    public static boolean hayObjetos() {

        return !objetos.isEmpty();
    }

    /**
     * Obtiene un objeto por índice.
     */
    public static ObjetoSubastable getObjetoPorIndice(int indice) {
        if (indice < 0 || indice >= objetos.size()) {
            return null;
        }
        return objetos.get(indice);
    }

    /**
     * Registra una subasta si no existe previamente.
     */
    public static boolean registrarSubasta(Subasta subasta) {
        if (subasta == null || existeSubasta(subasta)) {
            return false;
        }
        subastas.add(subasta);
        return true;
    }

    /**
     * Indica si una subasta ya existe en la lista.
     */
    public static boolean existeSubasta(Subasta subasta) {

        return subastas.contains(subasta);
    }

    /**
     * Obtiene todas las subastas registradas.
     */
    public static ArrayList<Subasta> getSubastas() {

        return subastas;
    }

    /**
     * Indica si hay subastas registradas.
     */
    public static boolean haySubastas() {

        return !subastas.isEmpty();
    }

    /**
     * Obtiene una subasta por índice.
     */
    public static Subasta getSubastaPorIndice(int indice) {
        if (indice < 0 || indice >= subastas.size()) {
            return null;
        }
        return subastas.get(indice);
    }

    /**
     * Registra una oferta.
     */
    public static void registrarOferta(Oferta oferta) {
        if (oferta != null) {
            ofertas.add(oferta);
        }
    }

    /**
     * Obtiene todas las ofertas registradas.
     */
    public static ArrayList<Oferta> getOfertas() {

        return ofertas;
    }

    /**
     * Indica si hay ofertas registradas.
     */
    public static boolean hayOfertas() {

        return !ofertas.isEmpty();
    }

    /**
     * Registra una orden de adjudicación.
     */
    public static void registrarOrden(OrdenAdjudicacion orden) {
        if (orden != null) {
            ordenes.add(orden);
        }
    }

    public static boolean registrarCategoria(Categoria categoria) {
        if (categoria == null || categorias.contains(categoria)) {
            return false;
        }

        categorias.add(categoria);
        return true;
    }

    public static ArrayList<Categoria> getCategorias() {
        return categorias;
    }

    public static Usuario buscarUsuarioPorCorreo(String correo) {
        for (Usuario usuario : usuarios) {
            if (usuario.getCorreoElectronico().equalsIgnoreCase(correo)) {
                return usuario;
            }
        }

        return null;
    }

    public static boolean modificarUsuario(String id, String nuevoNombre, String nuevoCorreo) {
        for (Usuario usuario : usuarios) {
            if (usuario.getIdentificacion().equals(id)) {
                usuario.setNombreCompleto(nuevoNombre);
                usuario.setCorreoElectronico(nuevoCorreo);
                return true;
            }
        }

        return false;
    }

    public static boolean activarUsuario(String id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getIdentificacion().equals(id)) {
                usuario.activar();
                return true;
            }
        }

        return false;
    }

    public static boolean inactivarUsuario(String id) {
        for (Usuario usuario : usuarios) {
            if (usuario.getIdentificacion().equals(id)) {
                usuario.inactivar();
                return true;
            }
        }

        return false;
    }

    /**
     * Obtiene todas las órdenes registradas.
     */
    public static ArrayList<OrdenAdjudicacion> getOrdenes() {

        return ordenes;
    }

    public static Usuario buscarUsuarioPorId(String idUsuario) {
        for (Usuario usuario : usuarios) {
            if (usuario.getIdentificacion().equals(idUsuario)) {
                return usuario;
            }
        }

        return null;
    }

    /**
     * Compara dos objetos Data.
     */
    @Override
    public boolean equals(Object obj) {

        return this == obj;
    }
}