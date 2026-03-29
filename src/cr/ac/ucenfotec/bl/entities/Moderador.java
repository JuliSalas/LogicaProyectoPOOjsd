package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDate;

/**
 * Representa al moderador del sistema.
 * Solo debe existir un moderador dentro de la plataforma.
 */
public class Moderador extends Usuario {

    /**
     * Constructor por defecto de la clase Moderador.
     */
    public Moderador() {
        super();
    }

    /**
     * Construye un moderador con sus datos principales.
     */
    public Moderador(String nombreCompleto, String identificacion, LocalDate fechaNacimiento,
                     String contrasena, String correoElectronico) {
        super(nombreCompleto, identificacion, fechaNacimiento, contrasena, correoElectronico);
    }

    /**
     * Obtiene el tipo de usuario.
     */
    @Override
    public String getTipoUsuario() {
        return "Moderador";
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }

        Moderador other = (Moderador) obj;

        return this.getIdentificacion() != null &&
                this.getIdentificacion().equals(other.getIdentificacion());
    }
}
