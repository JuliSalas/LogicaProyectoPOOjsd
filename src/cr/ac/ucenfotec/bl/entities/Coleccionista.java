package cr.ac.ucenfotec.bl.entities;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Representa a un coleccionista dentro del sistema de subastas.
 */
public class Coleccionista extends Usuario {

    private double puntuacion;
    private String direccion;
    private ArrayList<String> intereses;
    private ArrayList<ObjetoSubastable> objetosPropios;
    private boolean moderador;

    /**
     * Constructor por defecto de la clase Coleccionista.
     */
    public Coleccionista() {
        super();
        intereses = new ArrayList<>();
        objetosPropios = new ArrayList<>();
    }

    /**
     * Construye un coleccionista con sus datos principales.
     */
    public Coleccionista(String nombreCompleto, String identificacion, LocalDate fechaNacimiento,
                         String contrasena, String correoElectronico,
                         double puntuacion, String direccion) {
        super(nombreCompleto, identificacion, fechaNacimiento, contrasena, correoElectronico);
        this.puntuacion = puntuacion;
        this.direccion = direccion;
        this.moderador = false;
        intereses = new ArrayList<>();
        objetosPropios = new ArrayList<>();
    }

    /**
     * Obtiene la puntuacion del coleccionista.
     */
    public double getPuntuacion() {

        return puntuacion;
    }

    /**
     * Modifica la puntuacion del coleccionista.
     */
    public void setPuntuacion(double puntuacion) {

        this.puntuacion = puntuacion;
    }

    /**
     * Obtiene la direccion del coleccionista.
     */
    public String getDireccion() {

        return direccion;
    }

    /**
     * Modifica la direccion del coleccionista.
     */
    public void setDireccion(String direccion) {

        this.direccion = direccion;
    }

    /**
     * Obtiene la lista de intereses del coleccionista.
     */
    public ArrayList<String> getIntereses() {

        return intereses;
    }

    /**
     * Modifica la lista de intereses del coleccionista.
     */
    public void setIntereses(ArrayList<String> intereses) {

        this.intereses = intereses;
    }

    /**
     * Obtiene la lista de objetos propios del coleccionista.
     */
    public ArrayList<ObjetoSubastable> getObjetosPropios() {

        return objetosPropios;
    }

    /**
     * Modifica la lista de objetos propios del coleccionista.
     */
    public void setObjetosPropios(ArrayList<ObjetoSubastable> objetosPropios) {

        this.objetosPropios = objetosPropios;
    }

    /**
     * Agrega un interes a la lista de intereses del coleccionista.
     */
    public void agregarInteres(String interes) {

        intereses.add(interes);
    }

    /**
     * Agrega un objeto a la lista de objetos propios del coleccionista.
     */
    public void agregarObjetoPropio(ObjetoSubastable objeto) {

        objetosPropios.add(objeto);
    }

    public boolean isModerador() {
        return moderador;
    }

    public void setModerador(boolean moderador) {
        this.moderador = moderador;
    }

    public void asignarComoModerador() {
        this.moderador = true;
    }

    /**
     * Obtiene el tipo de usuario.
     */
    @Override
    public String getTipoUsuario() {

        return "Coleccionista";
    }

    /**
     * Devuelve una representacion en texto del coleccionista.
     */
    @Override
    public String toString() {
        return super.toString()
                + " | Puntuacion: " + puntuacion
                + " | Direccion: " + direccion
                + " | Intereses: " + intereses.size()
                + " | Objetos propios: " + objetosPropios.size() + " | Moderador: " + moderador;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }
}
