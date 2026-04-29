package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDate;

/**
 * Representa a un vendedor dentro del sistema de subastas.
 */
public class Vendedor extends Usuario {

    private double puntuacion;
    private String direccion;

    /**
     * Constructor por defecto de la clase Vendedor.
     */
    public Vendedor() {
        super();
    }

    /**
     * Construye un vendedor con sus datos principales.
     */
    public Vendedor(String nombreCompleto, String identificacion, LocalDate fechaNacimiento,
                    String contrasena, String correoElectronico,
                    double puntuacion, String direccion) {
        super(nombreCompleto, identificacion, fechaNacimiento, contrasena, correoElectronico);
        this.puntuacion = puntuacion;
        this.direccion = direccion;
    }

    /**
     * Obtiene la puntuacion del vendedor.
     */
    public double getPuntuacion() {
        return puntuacion;
    }

    /**
     * Modifica la puntuacion del vendedor.
     */
    public void setPuntuacion(double puntuacion) {
        this.puntuacion = puntuacion;
    }

    /**
     * Obtiene la direccion del vendedor.
     */
    public String getDireccion() {
        return direccion;
    }

    /**
     * Modifica la direccion del vendedor.
     */
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    /**
     * Obtiene el tipo de usuario.
     */
    @Override
    public String getTipoUsuario() {

        return "Vendedor";
    }

    /**
     * Devuelve una representacion en texto del vendedor.
     */
    @Override
    public String toString() {
        return super.toString()
                + " | Puntuacion: " + puntuacion
                + " | Direccion: " + direccion;
    }

    /**
     * Compara dos vendedores usando la logica heredada de Usuario.
     */
    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
