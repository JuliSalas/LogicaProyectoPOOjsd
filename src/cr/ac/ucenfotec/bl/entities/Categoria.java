package cr.ac.ucenfotec.bl.entities;

/**
 * Representa una categoría para clasificar objetos o subastas.
 */
public class Categoria {

    private String nombre;
    private String descripcion;

    public Categoria() {
    }

    public Categoria(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Categoría: " + nombre + " | Descripción: " + descripcion;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;

        if (obj == null || this.getClass() != obj.getClass()) return false;

        Categoria other = (Categoria) obj;

        return this.nombre != null &&
                this.nombre.equalsIgnoreCase(other.getNombre());
    }
}
