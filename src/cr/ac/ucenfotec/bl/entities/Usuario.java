package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDate;
import java.time.Period;

/**
 * Representa un usuario general dentro del sistema de subastas.
 * Esta clase funciona como base para los diferentes tipos de usuario.
 */
public class Usuario {

    private String nombreCompleto;
    private String identificacion;
    private LocalDate fechaNacimiento;
    private String contrasena;
    private String correoElectronico;
    private boolean activo = true;

    /**
     * Constructor por defecto de la clase Usuario.
     */
    public Usuario() {
    }

    /**
     * Construye un usuario con sus datos principales.
     */

    public Usuario(String nombreCompleto, String identificacion, LocalDate fechaNacimiento,
                   String contrasena, String correoElectronico) {
        this.nombreCompleto = nombreCompleto;
        this.identificacion = identificacion;
        this.fechaNacimiento = fechaNacimiento;
        this.contrasena = contrasena;
        this.correoElectronico = correoElectronico;
        this.activo = true;
    }

    /**
     * Obtiene el nombre completo del usuario.
     */
    public String getNombreCompleto() {

        return nombreCompleto;
    }

    /**
     * Modifica el nombre completo del usuario.
     */
    public void setNombreCompleto(String nombreCompleto) {

        this.nombreCompleto = nombreCompleto;
    }

    /**
     * Obtiene la identificacion del usuario.
     */
    public String getIdentificacion() {

        return identificacion;
    }

    /**
     * Modifica la identificacion del usuario.
     */
    public void setIdentificacion(String identificacion) {

        this.identificacion = identificacion;
    }

    /**
     * Obtiene la fecha de nacimiento del usuario.
     */
    public LocalDate getFechaNacimiento() {

        return fechaNacimiento;
    }

    /**
     * Modifica la fecha de nacimiento del usuario.
     */
    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    /**
     * Obtiene la contrasena del usuario.
     */
    public String getContrasena() {

        return contrasena;
    }

    /**
     * Modifica la contrasena del usuario.
     */
    public void setContrasena(String contrasena) {

        this.contrasena = contrasena;
    }

    /**
     * Obtiene el correo electronico del usuario.
     */
    public String getCorreoElectronico() {

        return correoElectronico;
    }

    /**
     * Modifica el correo electronico del usuario.
     */
    public void setCorreoElectronico(String correoElectronico) {

        this.correoElectronico = correoElectronico;
    }

    /**
     * Calcula la edad del usuario a partir de su fecha de nacimiento.
     */
    public int getEdad() {
        if (fechaNacimiento == null) {
            return 0;
        }
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

    /**
     * Indica si el usuario es mayor de edad.
     */
    public boolean esMayorDeEdad() {

        return getEdad() >= 18;
    }

    /**
     * Obtiene el tipo de usuario.
     */
    public String getTipoUsuario() {

        return "Usuario";
    }

    public boolean isActivo() {
        return activo;
    }

    public void setActivo(boolean activo) {
        this.activo = activo;
    }

    public void activar() {
        this.activo = true;
    }

    public void inactivar() {
        this.activo = false;
    }

    /**
     * Devuelve una representacion en texto del usuario.
     */
    @Override
    public String toString() {
        return "Tipo: " + getTipoUsuario()
                + " | Nombre: " + nombreCompleto
                + " | ID: " + identificacion
                + " | Edad: " + getEdad()
                + " | Correo: " + correoElectronico + " | Activo: " + activo;
    }

    /**
     * Compara dos usuarios con base en su identificacion.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }

        Usuario other = (Usuario) obj;

        return this.getIdentificacion() != null &&
                this.getIdentificacion().equals(other.getIdentificacion());
    }
}
