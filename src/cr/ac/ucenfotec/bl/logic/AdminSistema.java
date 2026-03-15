package cr.ac.ucenfotec.bl.logic;

import cr.ac.ucenfotec.bl.entities.Usuario;
import cr.ac.ucenfotec.bl.entities.Subasta;
import cr.ac.ucenfotec.bl.entities.Oferta;
import cr.ac.ucenfotec.dl.Data;

public class AdminSistema {

    public void registrarUsuario(String nombre, String id, int edad, String correo){
        Usuario tmpUsuario = new Usuario(nombre, id, edad, correo);
        Data.usuarios.add(tmpUsuario);
    }

    public void listarUsuarios(){
        for(Usuario u : Data.usuarios){
            System.out.println(u);
        }
    }

    public void crearSubasta(String fecha, Usuario creador, double precioMin){
        Subasta subasta = new Subasta(fecha, creador, precioMin, "Activa");
        Data.subastas.add(subasta);
    }

    public void listarSubastas(){
        for(Subasta s : Data.subastas){
            System.out.println(s);
        }
    }

    public void crearOferta(Usuario usuario, double precio, Subasta subasta){
        Oferta oferta = new Oferta(usuario, precio);
        Data.ofertas.add(oferta);
        subasta.agregarOferta(oferta);
    }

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