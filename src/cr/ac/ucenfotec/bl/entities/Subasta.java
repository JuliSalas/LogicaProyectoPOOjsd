package cr.ac.ucenfotec.bl.entities;

import java.util.ArrayList;

public class Subasta {

    private String fechaVencimiento;
    private Usuario creador;
    private double precioMinimo;
    private String estado;

    private ArrayList<Oferta> listaOfertas;

    public Subasta(){
        listaOfertas = new ArrayList<>();
    }

    public Subasta(String fechaVencimiento, Usuario creador, double precioMinimo, String estado){
        this.fechaVencimiento = fechaVencimiento;
        this.creador = creador;
        this.precioMinimo = precioMinimo;
        this.estado = estado;
        listaOfertas = new ArrayList<>();
    }

    public Subasta(String fecha, String creador, double precioMin, String activa) {
    }

    public void agregarOferta(Oferta oferta){
        listaOfertas.add(oferta);
    }

    @Override
    public String toString(){
        return "Creador: " + creador.getNombre() +
                " | Precio mínimo: " + precioMinimo +
                " | Estado: " + estado +
                " | Ofertas: " + listaOfertas.size();
    }

}
