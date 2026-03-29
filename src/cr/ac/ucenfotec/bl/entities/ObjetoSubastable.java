package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDate;
import java.time.Period;

/**
 * Representa un objeto que puede ser incluido dentro de una subasta.
 */
public class ObjetoSubastable {

    private String nombre;
    private String descripcion;
    private String estado;
    private LocalDate fechaCompra;

    /**
     * Constructor por defecto de la clase ObjetoSubastable.
     */
    public ObjetoSubastable() {
    }

    /**
     * Construye un objeto subastable con sus datos principales.
     */
    public ObjetoSubastable(String nombre, String descripcion, String estado, LocalDate fechaCompra) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.estado = estado;
        this.fechaCompra = fechaCompra;
    }

    /**
     * Obtiene el nombre del objeto.
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Modifica el nombre del objeto.
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Obtiene la descripcion del objeto.
     */
    public String getDescripcion() {
        return descripcion;
    }

    /**
     * Modifica la descripcion del objeto.
     */
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    /**
     * Obtiene el estado del objeto.
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Modifica el estado del objeto.
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Obtiene la fecha de compra del objeto.
     */
    public LocalDate getFechaCompra() {
        return fechaCompra;
    }

    /**
     * Modifica la fecha de compra del objeto.
     */
    public void setFechaCompra(LocalDate fechaCompra) {
        this.fechaCompra = fechaCompra;
    }

    /**
     * Calcula la antiguedad del objeto a partir de la fecha de compra.
     */
    public String getAntiguedad() {
        if (fechaCompra == null) {
            return "Sin fecha";
        }

        Period p = Period.between(fechaCompra, LocalDate.now());
        return p.getYears() + " años, " + p.getMonths() + " meses, " + p.getDays() + " dias";
    }

    /**
     * Devuelve una representacion en texto del objeto subastable.
     */
    @Override
    public String toString() {
        return "Nombre: " + nombre
                + " | Descripcion: " + descripcion
                + " | Estado: " + estado
                + " | Fecha compra: " + fechaCompra
                + " | Antiguedad: " + getAntiguedad();
    }

    /**
     * Compara dos objetos subastables por nombre y fecha de compra.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }

        ObjetoSubastable other = (ObjetoSubastable) obj;

        return this.getNombre() != null &&
                this.getFechaCompra() != null &&
                this.getNombre().equals(other.getNombre()) &&
                this.getFechaCompra().equals(other.getFechaCompra());
    }
}