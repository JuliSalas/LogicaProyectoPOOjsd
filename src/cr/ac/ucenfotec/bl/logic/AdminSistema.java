package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.Usuario;
import cr.ac.ucenfotec.bl.entities.Subasta;
import cr.ac.ucenfotec.bl.entities.Oferta;
import cr.ac.ucenfotec.dl.Data;

/**
 * Clase que administra las operaciones principales del sistema de subastas.
 * Permite registrar usuarios, crear subastas y registrar ofertas.
 */
public class AdminSistema {

    /**
     * Registra un nuevo usuario en el sistema.
     */
    public void registrarUsuario(String nombre, String id, int edad, String correo){
        Usuario tmpUsuario = new Usuario(nombre, id, edad, correo);
        Data.usuarios.add(tmpUsuario);
    }

    /**
     * Muestra todos los usuarios registrados.
     */
    public void listarUsuarios(){
        for(Usuario u : Data.usuarios){
            System.out.println(u);
        }
    }

    /**
     * Crea una nueva subasta.
     */
    public void crearSubasta(String fecha, Usuario creador, double precioMin){
        Subasta subasta = new Subasta(fecha, creador, precioMin, "Activa");
        Data.subastas.add(subasta);
    }

    /**
     * Muestra todas las subastas registradas.
     */
    public void listarSubastas(){
        for(Subasta s : Data.subastas){
            System.out.println(s);
        }
    }

    /**
     * Registra una nueva oferta en una subasta.
     */
    public void crearOferta(Usuario usuario, double precio, Subasta subasta){
        Oferta oferta = new Oferta(usuario, precio);
        Data.ofertas.add(oferta);
        subasta.agregarOferta(oferta);
    }

    /**
     * Muestra todas las ofertas registradas.
     */
    public void listarOfertas(){
        if(Data.ofertas.isEmpty()){
            System.out.println("No hay ofertas registradas.");
        } else {
            for(Oferta o : Data.ofertas){
                System.out.println(o);
            }
        }
    }
}