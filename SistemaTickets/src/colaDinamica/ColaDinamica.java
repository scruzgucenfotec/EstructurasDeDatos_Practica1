package colaDinamica;
import listaEnlazada.Ticket;
import java.util.ArrayList;

public class ColaDinamica {

    //Atributo
    private ArrayList<Ticket> elementos;

    //Constructor
    public ColaDinamica() {
        elementos = new ArrayList<>();
    }

    //Metodo estaVacia
    public boolean estaVacia(){
        return elementos.isEmpty();
    }

    //Metodo insertar
    public void insertar(Ticket elemento){
        /*
        Inserta un ticket al final de la cola.
        Los tickets se almacenan respetando
        el orden en que fueron creados.
        */
        elementos.add(elemento);
    }

    //Metodo eliminar
    public Ticket eliminar(){

        //Si esta vacia, retorna null. Si no, se elimina el ticket del frente.
        if (estaVacia()){
            return null;
        }

        // Elimina y retorna el ticket que se encuentra al frente de la cola.
        return elementos.remove(0);
    }

    //Metodo verFrente
    public Ticket verFrente(){

        //Si esta vacia, retorna null. Si no, se muestra el ticket del frente.
        if (estaVacia()){
            return null;
        }

        // Retorna el ticket que está al frente sin eliminarlo de la cola.
        return elementos.get(0);
    }
}
