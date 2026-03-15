package cr.ac.ucenfotec.bl.entities;

import java.util.ArrayList;
/**
 * Representa una subasta dentro del sistema.
 * Una subasta tiene un usuario creador y puede recibir múltiples ofertas.
 */
public class Subasta {

    private String fechaVencimiento;
    private Usuario creador;
    private double precioMinimo;
    private String estado;

    private ArrayList<Oferta> listaOfertas;

    /**
     * Constructor por defecto.
     */
    public Subasta(){
        listaOfertas = new ArrayList<>();
    }

    /**
     * Constructor que inicializa los datos de la subasta.
     */
    public Subasta(String fechaVencimiento, Usuario creador, double precioMinimo, String estado){
        this.fechaVencimiento = fechaVencimiento;
        this.creador = creador;
        this.precioMinimo = precioMinimo;
        this.estado = estado;
        listaOfertas = new ArrayList<>();
    }

    /**
     * Agrega una oferta a la lista de ofertas de la subasta.
     */
    public void agregarOferta(Oferta oferta){
        listaOfertas.add(oferta);
    }

    /**
     * Devuelve la representación en texto de la subasta.
     */
    @Override
    public String toString(){
        return "Creador: " + creador.getNombre() +
                " | Precio mínimo: " + precioMinimo +
                " | Estado: " + estado +
                " | Ofertas: " + listaOfertas.size();
    }

}