package cr.ac.ucenfotec.bl.entities;

import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;

/**
 * Representa una subasta dentro del sistema.
 */
public class Subasta {

    private LocalDateTime fechaVencimiento;
    private Usuario creador;
    private double precioMinimoAceptacion;
    private String estado;
    private ArrayList<ObjetoSubastable> objetosSubastados;
    private ArrayList<Oferta> listaOfertas;
    private Usuario moderadorAsignado;
    private Usuario ganador;
    private boolean adjudicacionAceptada;

    /**
     * Constructor por defecto de la clase Subasta.
     */
    public Subasta() {
        objetosSubastados = new ArrayList<>();
        listaOfertas = new ArrayList<>();
    }

    /**
     * Construye una subasta con sus datos principales.
     */
    public Subasta(LocalDateTime fechaVencimiento, Usuario creador,
                   double precioMinimoAceptacion, String estado) {
        this.fechaVencimiento = fechaVencimiento;
        this.creador = creador;
        this.precioMinimoAceptacion = precioMinimoAceptacion;
        this.estado = estado;
        this.adjudicacionAceptada = false;
        objetosSubastados = new ArrayList<>();
        listaOfertas = new ArrayList<>();
    }

    /**
     * Obtiene la fecha de vencimiento de la subasta.
     */
    public LocalDateTime getFechaVencimiento() {
        return fechaVencimiento;
    }

    /**
     * Modifica la fecha de vencimiento de la subasta.
     */
    public void setFechaVencimiento(LocalDateTime fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    /**
     * Obtiene el creador de la subasta.
     */
    public Usuario getCreador() {
        return creador;
    }

    /**
     * Modifica el creador de la subasta.
     */
    public void setCreador(Usuario creador) {
        this.creador = creador;
    }

    /**
     * Obtiene el precio minimo de aceptacion.
     */
    public double getPrecioMinimoAceptacion() {
        return precioMinimoAceptacion;
    }

    /**
     * Modifica el precio minimo de aceptacion.
     */
    public void setPrecioMinimoAceptacion(double precioMinimoAceptacion) {
        this.precioMinimoAceptacion = precioMinimoAceptacion;
    }

    /**
     * Obtiene el estado de la subasta.
     */
    public String getEstado() {
        return estado;
    }

    /**
     * Modifica el estado de la subasta.
     */
    public void setEstado(String estado) {
        this.estado = estado;
    }

    /**
     * Obtiene la lista de objetos subastados.
     */
    public ArrayList<ObjetoSubastable> getObjetosSubastados() {
        return objetosSubastados;
    }

    /**
     * Modifica la lista de objetos subastados.
     */
    public void setObjetosSubastados(ArrayList<ObjetoSubastable> objetosSubastados) {
        this.objetosSubastados = objetosSubastados;
    }

    /**
     * Obtiene la lista de ofertas de la subasta.
     */
    public ArrayList<Oferta> getListaOfertas() {
        return listaOfertas;
    }

    /**
     * Modifica la lista de ofertas de la subasta.
     */
    public void setListaOfertas(ArrayList<Oferta> listaOfertas) {
        this.listaOfertas = listaOfertas;
    }

    /**
     * Agrega un objeto a la lista de objetos subastados.
     */
    public void agregarObjeto(ObjetoSubastable objeto) {
        objetosSubastados.add(objeto);
    }

    /**
     * Agrega una oferta a la lista de ofertas de la subasta.
     */
    public void agregarOferta(Oferta oferta) {
        listaOfertas.add(oferta);
    }

    public Usuario getModeradorAsignado() {
        return moderadorAsignado;
    }

    public void setModeradorAsignado(Usuario moderadorAsignado) {
        this.moderadorAsignado = moderadorAsignado;
    }

    public Usuario getGanador() {
        return ganador;
    }

    public void setGanador(Usuario ganador) {
        this.ganador = ganador;
    }

    public boolean isAdjudicacionAceptada() {
        return adjudicacionAceptada;
    }

    public void setAdjudicacionAceptada(boolean adjudicacionAceptada) {
        this.adjudicacionAceptada = adjudicacionAceptada;
    }

    public int getCantidadOfertas() {
        return listaOfertas.size();
    }

    public Oferta getOfertaMayor() {
        if (listaOfertas.isEmpty()) {
            return null;
        }

        Oferta mayor = listaOfertas.get(0);

        for (Oferta oferta : listaOfertas) {
            if (oferta.getPrecioOfertado() > mayor.getPrecioOfertado()) {
                mayor = oferta;
            }
        }

        return mayor;
    }

    public void cerrarSubasta() {
        this.estado = "Cerrada";
    }

    public void asignarGanador() {
        Oferta ofertaMayor = getOfertaMayor();

        if (ofertaMayor != null) {
            this.ganador = ofertaMayor.getOferente();
        }
    }

    public void aceptarAdjudicacion() {
        this.adjudicacionAceptada = true;
    }

    /**
     * Calcula el tiempo restante de la subasta.
     */
    public String getTiempoRestante() {
        if (fechaVencimiento == null) {
            return "Sin fecha";
        }

        Duration duracion = Duration.between(LocalDateTime.now(), fechaVencimiento);

        if (duracion.isNegative()) {
            return "Vencida";
        }

        long dias = duracion.toDays();
        long horas = duracion.toHours() % 24;
        long minutos = duracion.toMinutes() % 60;
        long segundos = duracion.getSeconds() % 60;

        return dias + " dias, " + horas + " horas, " + minutos + " minutos, " + segundos + " segundos";
    }

    /**
     * Obtiene la puntuacion del creador si es vendedor o coleccionista.
     */
    public double getPuntuacionCreador() {
        if (creador instanceof Vendedor) {
            return ((Vendedor) creador).getPuntuacion();
        }

        if (creador instanceof Coleccionista) {
            return ((Coleccionista) creador).getPuntuacion();
        }

        return 0;
    }

    /**
     * Devuelve una representacion en texto de la subasta.
     */
    @Override
    public String toString() {
        return "Creador: " + (creador != null ? creador.getNombreCompleto() : "Sin creador")
                + " | Puntuacion creador: " + getPuntuacionCreador()
                + " | Precio minimo: " + precioMinimoAceptacion
                + " | Estado: " + estado
                + " | Objetos: " + objetosSubastados.size()
                + " | Ofertas: " + listaOfertas.size()
                + " | Tiempo restante: " + getTiempoRestante();
    }

    /**
     * Compara dos subastas por creador y fecha de vencimiento.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || this.getClass() != obj.getClass()) {
            return false;
        }

        Subasta other = (Subasta) obj;

        return this.getCreador() != null &&
                this.getFechaVencimiento() != null &&
                this.getCreador().equals(other.getCreador()) &&
                this.getFechaVencimiento().equals(other.getFechaVencimiento());
    }
}