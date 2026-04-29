package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDateTime;

/**
 * Representa una oferta realizada por un usuario sobre una subasta.
 */
public class Oferta {

    private Usuario oferente;
    private double precioOfertado;
    private LocalDateTime fechaOferta;

    /**
     * Constructor por defecto de la clase Oferta.
     */
    public Oferta() {
    }

    /**
     * Construye una oferta con el oferente y el precio indicado.
     */
    public Oferta(Usuario oferente, double precioOfertado) {
        this.oferente = oferente;
        this.precioOfertado = precioOfertado;
        this.fechaOferta = LocalDateTime.now();
    }

    /**
     * Obtiene el oferente de la oferta.
     */
    public Usuario getOferente() {
        return oferente;
    }

    /**
     * Modifica el oferente de la oferta.
     */
    public void setOferente(Usuario oferente) {
        this.oferente = oferente;
    }

    /**
     * Obtiene el precio ofertado.
     */
    public double getPrecioOfertado() {
        return precioOfertado;
    }

    /**
     * Modifica el precio ofertado.
     */
    public void setPrecioOfertado(double precioOfertado) {
        this.precioOfertado = precioOfertado;
    }

    /**
     * Obtiene la puntuacion del oferente si es vendedor o coleccionista.
     */

    public LocalDateTime getFechaOferta() {
        return fechaOferta;
    }

    public void setFechaOferta(LocalDateTime fechaOferta) {
        this.fechaOferta = fechaOferta;
    }

    public double getPuntuacionOferente() {
        if (oferente instanceof Vendedor) {
            return ((Vendedor) oferente).getPuntuacion();
        }

        if (oferente instanceof Coleccionista) {
            return ((Coleccionista) oferente).getPuntuacion();
        }

        return 0;
    }

    /**
     * Devuelve una representacion en texto de la oferta.
     */
    @Override
    public String toString() {
        String nombreOferente = "Sin oferente";

        if (oferente != null) {
            nombreOferente = oferente.getNombreCompleto();
        }

        return "Oferente: " + nombreOferente
                + " | Puntuacion: " + getPuntuacionOferente()
                + " | Precio: " + precioOfertado + " | Fecha oferta: " + fechaOferta;
    }

    /**
     * Compara dos ofertas por oferente y precio ofertado.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }

        Oferta other = (Oferta) obj;

        return this.getOferente() != null &&
                this.getOferente().equals(other.getOferente()) &&
                this.getPrecioOfertado() == other.getPrecioOfertado();
    }
}
