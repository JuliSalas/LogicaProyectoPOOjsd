package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Representa una orden de adjudicacion generada al finalizar una subasta.
 */
public class OrdenAdjudicacion {

    private String nombreCompletoGanador;
    private LocalDate fechaOrden;
    private ArrayList<ObjetoSubastable> detalleObjetosAdjudicados;
    private double precioTotal;

    /**
     * Constructor por defecto de la clase OrdenAdjudicacion.
     */
    public OrdenAdjudicacion() {
        detalleObjetosAdjudicados = new ArrayList<>();
    }

    /**
     * Construye una orden de adjudicacion con sus datos principales.
     */
    public OrdenAdjudicacion(String nombreCompletoGanador, LocalDate fechaOrden, double precioTotal) {
        this.nombreCompletoGanador = nombreCompletoGanador;
        this.fechaOrden = fechaOrden;
        this.precioTotal = precioTotal;
        detalleObjetosAdjudicados = new ArrayList<>();
    }

    /**
     * Obtiene el nombre del ganador.
     */
    public String getNombreCompletoGanador() {
        return nombreCompletoGanador;
    }

    /**
     * Modifica el nombre del ganador.
     */
    public void setNombreCompletoGanador(String nombreCompletoGanador) {
        this.nombreCompletoGanador = nombreCompletoGanador;
    }

    /**
     * Obtiene la fecha de la orden.
     */
    public LocalDate getFechaOrden() {
        return fechaOrden;
    }

    /**
     * Modifica la fecha de la orden.
     */
    public void setFechaOrden(LocalDate fechaOrden) {
        this.fechaOrden = fechaOrden;
    }

    /**
     * Obtiene el detalle de objetos adjudicados.
     */
    public ArrayList<ObjetoSubastable> getDetalleObjetosAdjudicados() {
        return detalleObjetosAdjudicados;
    }

    /**
     * Modifica el detalle de objetos adjudicados.
     */
    public void setDetalleObjetosAdjudicados(ArrayList<ObjetoSubastable> detalleObjetosAdjudicados) {
        this.detalleObjetosAdjudicados = detalleObjetosAdjudicados;
    }

    /**
     * Obtiene el precio total de la orden.
     */
    public double getPrecioTotal() {
        return precioTotal;
    }

    /**
     * Modifica el precio total de la orden.
     */
    public void setPrecioTotal(double precioTotal) {
        this.precioTotal = precioTotal;
    }

    /**
     * Agrega un objeto al detalle de objetos adjudicados.
     */
    public void agregarObjeto(ObjetoSubastable objeto) {
        detalleObjetosAdjudicados.add(objeto);
    }

    /**
     * Devuelve una representacion en texto de la orden de adjudicacion.
     */
    @Override
    public String toString() {
        return "Ganador: " + nombreCompletoGanador
                + " | Fecha orden: " + fechaOrden
                + " | Objetos adjudicados: " + detalleObjetosAdjudicados.size()
                + " | Precio total: " + precioTotal;
    }

    /**
     * Compara dos ordenes de adjudicacion por ganador y fecha.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }

        OrdenAdjudicacion other = (OrdenAdjudicacion) obj;

        return this.getNombreCompletoGanador() != null &&
                this.getFechaOrden() != null &&
                this.getNombreCompletoGanador().equals(other.getNombreCompletoGanador()) &&
                this.getFechaOrden().equals(other.getFechaOrden());
    }
}