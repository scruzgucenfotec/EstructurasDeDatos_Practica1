package listaEnlazada;

public class ListaEnlazada {

    //Atributo
    private Ticket primero;

    //Constructor
    public ListaEnlazada() {
        primero = null;
    }

    //Metodo: estaVacia
    public boolean estaVacia(){
        return primero == null;
    }

    //Metodo: insertarInicio
    public void insertarInicio(String nombreCompleto, String descripcion){
        Ticket nodo = new Ticket(nombreCompleto, descripcion);
        nodo.setSiguiente(primero);
        primero = nodo;
    }

    //Metodo: insertarFinal
    public void insertarFinal(Ticket nodo){

        //Si esta vacia, se retorna despues de asignar el valor de nodo a primero.
        if (estaVacia()){
            primero = nodo;
            return;
        }

        //Se crea una variable temporal tipo NodoTicket, tomando el valor de primero.
        Ticket temp = primero;

        //Hasta que el siguiente de temp no sea null, se asigna al siguiente.
        while(temp.getSiguiente()!=null){
            temp = temp.getSiguiente();
        }

        //nodo se convierte en el siguiente de temp.
        temp.setSiguiente(nodo);
    }

    //Metodo: buscar
    public Ticket buscar(int id){

        //Si esta vacia, retorna null.
        if (estaVacia()){
            return null;
        }

        //Se crea una variable temporal tipo NodoTicket, tomando el valor de primero.
        Ticket temp = primero;

        //Mientras que temp no sea null, si su id es igual al ID que buscamos, retorna temp.
        while (temp != null){
            if (temp.getId() == id){
                return temp;
            }
            temp = temp.getSiguiente();
        }
        //Si no encuentra un ticket con el ID ingresado, retorna null.
        return null;
    }

    //Metodo: eliminar
    public Ticket eliminar(int id){

        //Si esta vacia, se retorna con el siguiente mensaje.
        if (estaVacia()){
            System.out.println("La lista esta vacia.");
            return null;
        }

        // temp se utiliza para recorrer la lista.
        // anterior mantiene referencia al nodo anterior al actual.
        Ticket temp = primero;
        Ticket anterior = temp;


        // Si el ticket a eliminar es el primero de la lista,
        // primero pasa a apuntar al siguiente nodo.
        if (temp == primero){
            primero = primero.getSiguiente();
            return temp;
        }

        // Se recorre la lista hasta encontrar el ID buscado
        // o llegar al final de la lista.
        while (temp != null && temp.getId() != id){
            anterior = temp;
            temp = temp.getSiguiente();
        }

        // Si temp es null significa que no se encontró el ticket.
        if (temp == null) {
            System.out.println("El ticket no fue encontrado.");
            return null;
        }

        // Se conecta el nodo anterior con el siguiente del nodo eliminado,
        // removiendo el ticket de la lista.
        anterior.setSiguiente(temp.getSiguiente());
        return temp;
    }

    //Metodo: mostrar
    public void mostrar(){
        //Si esta vacia, se retorna con el siguiente mensaje.
        if (estaVacia()){
            System.out.println("La lista esta vacia.");
            return;
        }
        //Variable temporal utilizada para recorrer toda la lista.
        Ticket temp = primero;

        //Se recorre toda la lista mostrando cada ticket almacenado.
        while (temp != null){
            System.out.println(temp);
            temp = temp.getSiguiente();
        }
    }
}
