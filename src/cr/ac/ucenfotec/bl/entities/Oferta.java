package cr.ac.ucenfotec.bl.entities;
/**
 * Representa una oferta realizada por un usuario en una subasta.
 */
public class Oferta {

    private Usuario oferente;
    private double precioOfertado;

    /**
     * Constructor por defecto.
     */
    public Oferta(){}

    /**
     * Constructor que inicializa una oferta.
     */
    public Oferta(Usuario oferente, double precioOfertado){
        this.oferente = oferente;
        this.precioOfertado = precioOfertado;
    }

    public Usuario getOferente(){
        return oferente;
    }

    public void setOferente(Usuario oferente){
        this.oferente = oferente;
    }

    public double getPrecioOfertado(){
        return precioOfertado;
    }

    public void setPrecioOfertado(double precioOfertado){
        this.precioOfertado = precioOfertado;
    }

    /**
     * Devuelve la representación en texto de la oferta.
     */
    @Override
    public String toString(){
        String nombreOferente = "Sin oferente";

        if(oferente != null){
            nombreOferente = oferente.getNombre();
        }

        return "Oferente: " + nombreOferente +
                " | Precio: " + precioOfertado;
    }
}
