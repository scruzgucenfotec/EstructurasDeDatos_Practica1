import colaDinamica.ColaDinamica;
import listaEnlazada.ListaEnlazada;
import listaEnlazada.Ticket;
import java.io.*;

public class Main {

    static BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
    static PrintStream out = System.out;

    //Se inicializan la lista y la cola para el funcionamiento del sistema.
    static ColaDinamica pendientes = new ColaDinamica();
    static ListaEnlazada resueltos = new ListaEnlazada();

    //MAIN
    public static void main(String[]args) throws IOException{
        menuPrincipal();
    }

    //-------------------------------------------------------------------------------------
    //RUTINAS DE MAIN PRINCIPAL
    //-------------------------------------------------------------------------------------
    static void menuPrincipal() throws IOException{
        /*
        Este es el menu principal, en donde se elige un usuario o un administrador
        para interactuar con el sistema. Esto se repite hasta que el usuario presione 0 (salir).
        */
        int opcion;
        do {
           out.println("""
                   ========MENU PRINCIPAL========
                   1. Ingresar como administrador
                   2. Ingresar como usuario
                   0. Salir
                   ==============================
                   Seleccione una opcion:
                   """);
           opcion = Integer.parseInt(in.readLine());
           procesarOpcionMenuPrincipal(opcion);
       } while (opcion != 0);
    }

    static void procesarOpcionMenuPrincipal(int opcion) throws IOException{
        /*
        Rutina que se encarga de procesar la opcion del usuario en el menu principal.
        */
        switch(opcion){
            case 1:
                menuAdmin();
                break;
            case 2:
                menuUsuario();
                break;
            case 0:
                out.println("Fin del programa...");
                System.exit(opcion);
            default:
                out.println("Opcion invalida.");
        }
    }

    //-------------------------------------------------------------------------------------
    //RUTINAS DE MAIN ADMINISTRADOR
    //-------------------------------------------------------------------------------------

    //ADMIN: MENU
    static void menuAdmin() throws IOException {
        /*
        Este es el menu de administrador.
        El administrador puede ver tickets pendientes y resolver tickets.
        Se muestra el ticket que esta en frente hasta que el administrador lo resuelva.
        Esto se repite hasta que el usuario presione 0 (cerrar sesión).
        */
        int opcion;
        do {
            out.println("""
                    ====MENU ADMINISTRADOR====
                    1. Ver tickets pendientes
                    2. Resolver ticket
                    0. Cerrar sesión
                    ==========================
                    Seleccione una opcion:
                    """);
            opcion = Integer.parseInt(in.readLine());
            procesarOpcionMenuAdmin(opcion);
        } while (opcion != 0);
    }

    //ADMIN: PROCESAR OPCION MENU
    static void procesarOpcionMenuAdmin(int opcion) throws IOException{
        /*
        Rutina que se encarga de procesar la opcion del administrador en el menú de administrador.
        */
        switch(opcion){
            case 1:
                verTicketsPendientes();
                break;
            case 2:
                resolverTicket();
                break;
            case 0:
                break;
            default:
                out.println("Opción invalida.");
        }
    }

    //ADMIN: VER TICKETS PENDIENTES
    static void verTicketsPendientes(){

        //Si la lista esta vacia, se imprime el mensaje y retorna la menu de admin.
        if(pendientes.estaVacia()){
            out.println("No hay tickets pendientes.");
            return;
        }

        // Se muestra el ticket que será atendido primero.
        out.println(pendientes.verFrente());
    }

    //ADMIN: RESOLVER TICKET
    static void resolverTicket(){

        // Se obtiene y elimina el ticket que está al frente de la cola.
        Ticket t = pendientes.eliminar();

        //Si t retorna null, entonces no hay tickets pendientes.
        if(t == null){
            out.println("No hay tickets pendientes.");
            return;
        }

        //Se resuelve el ticket por medio del metodo en NodoTicket.
        t.resolver();
        //Despues de resolver, el ticket pasa a la lista enlazada.
        resueltos.insertarFinal(t);

        out.println("Ticket resuelto correctamente.");
    }

    //-------------------------------------------------------------------------------------
    //RUTINAS DE MAIN USUARIO
    //-------------------------------------------------------------------------------------

    //USUARIO: MENU
    static void menuUsuario() throws IOException{
        /*
        Este es el menu de usuario.
        El usuario puede crear tickets y buscar tickets resueltos por IDs.
        Esto se repite hasta que el usuario presione 0 (cerrar sesión).
        */
       int opcion;
       do {
           out.println("""
                   =======MENU USUARIO=======
                   1. Crear ticket
                   2. Buscar ticket resuelto
                   0. Cerrar sesion
                   =========================
                   Seleccione una opcion:
                   """);
           opcion = Integer.parseInt(in.readLine());
           procesarOpcionMenuUsuario(opcion);
       } while (opcion != 0);
    }

    //USUARIO: PROCESAR OPCION DE MENU
    static void procesarOpcionMenuUsuario(int opcion) throws IOException{
        /*
        Rutina que se encarga de procesar la opcion del usuario en el menú de usuario.
        */
        switch(opcion){
            case 1:
                crearTicket();
                break;
            case 2:
                buscarTicketResuelto();
                break;
            case 0:
                break;
            default:
                out.println("Opcion invalida.");
        }
    }

    //USUARIO: CREAR TICKET
    static void crearTicket() throws IOException{
        //Se ingresa nombre completo de usuario y descripcion.
        out.println("Ingrese su nombre completo: ");
        String nombreCompleto = in.readLine();

        out.println("Ingrese la descripcion: ");
        String descripcion = in.readLine();

        //Se crea el ticket y se inserta en la Cola.
        Ticket t = new Ticket(nombreCompleto, descripcion);
        // El ticket recién creado se almacena en la cola de pendientes.
        pendientes.insertar(t);

        out.println("Ticket creado exitosamente.");
        out.println("ID asignado: " + t.getId());
    }

    //USUARIO: BUSCAR TICKET RESUELTO
    static void buscarTicketResuelto() throws IOException{

        //Se ingresa el ID del ticket que el usuario desea visualizar.
        out.println("Ingrese el ticket por ID: ");
        int id = Integer.parseInt(in.readLine());

        // Se busca el ticket dentro de la lista enlazada de tickets resueltos.
        Ticket t = resueltos.buscar(id);

        //Si el resultado motrado por medio de t retorna null, imprime el siguiente mensaje.
        if (t == null){
            out.println("El ticket no existe o se encuentra pendiente.");
            return;
        }

        // Se muestra toda la información del ticket encontrado.
        out.println(t);
    }
}
