package cr.ac.ucenfotec.dl;

import cr.ac.ucenfotec.bl.entities.Usuario;
import cr.ac.ucenfotec.bl.entities.Subasta;
import cr.ac.ucenfotec.bl.entities.Oferta;

import java.util.ArrayList;

/**
 * esta clase es la encargada de almacenar la información del sistema en memoria.
 * Utiliza listas para guardar usuarios, subastas y ofertas.
 */
public class Data {

    public static ArrayList<Usuario> usuarios = new ArrayList<>();
    public static ArrayList<Subasta> subastas = new ArrayList<>();
    public static ArrayList<Oferta> ofertas = new ArrayList<>();

}