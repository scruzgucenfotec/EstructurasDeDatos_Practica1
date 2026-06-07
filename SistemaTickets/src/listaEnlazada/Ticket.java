package listaEnlazada;

import java.time.*;

public class Ticket {

    //El contador se encarga de organizar los IDs, con el fin de que no se repitan.
    static private int contador = 1;

    //Atributos
    private int id;
    private String nombreCompleto;
    private String descripcion;
    private LocalDateTime fechaCreacion; //LocalDateTime muestra fecha y tiempo en 24h
    private LocalDateTime fechaResolucion;
    private String estado;

    //Referencia al siguiente nodo de la lista enlazada.
    private Ticket siguiente;

    //CONSTRUCTOR
    public Ticket(String nombreCompleto, String descripcion) {
        this.id  = contador++;
        this.nombreCompleto = nombreCompleto;
        this.descripcion = descripcion;
        this.fechaCreacion = LocalDateTime.now();
        this.fechaResolucion = null; //luego se asigna una fecha de resolucion.
        this.estado = "Pendiente";
    }

    //GETTERS
    public int getId() {
        return id;
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaResolucion() {
        return fechaResolucion;
    }

    public String getEstado() {
        return estado;
    }

    public Ticket getSiguiente() {
        return siguiente;
    }

    //SETTERS
    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setSiguiente(Ticket siguiente) {
        this.siguiente = siguiente;
    }

    //METODO RESUELTO
    public void resolver(){
        /*
        Marca el ticket como resuelto.
        Asigna la fecha actual como fecha de resolución
        y actualiza el estado a "Resuelto".
        */
        this.fechaResolucion = LocalDateTime.now();
        this.estado = "Resuelto";
    }

    @Override
    public String toString() {
        return "NodoTicket{" +
                "id=" + id +
                ", nombreCompleto='" + nombreCompleto + '\'' +
                ", decripcion='" + descripcion + '\'' +
                ", fechaCreacion=" + fechaCreacion +
                ", fechaResolucion=" + fechaResolucion +
                ", estado='" + estado + '\'' +
                '}';
    }
}
