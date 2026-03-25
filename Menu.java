
    import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Menu {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Metodos m = new Metodos();
        Validaciones v = new Validaciones();
        Stack<Obj> Pila = new Stack<>();
        Queue<Obj> Cola = new LinkedList<>();
        Pila p = new Pila();
        System.out.println("Que desea llenar 1) pila, 2) cola");
        int choise = v.ValidarEntero(sc);
        choise = v.ValidarRango(1, 2, choise, sc);
        String cadena = "";
        switch (choise) {
            case 1:
                cadena = "Pila";
                break;
            case 2:
                cadena = "Cola";
                break;

            default:
               // cadena = "Lista";
                break;
        }

        opcionesMenu om = new opcionesMenu();
        boolean seguir = true;
        int opt = 0;
        while (seguir) {
            opt = om.Menu(sc, cadena);
            switch (opt) {
                case 1:
                    if (choise == 1) {
                        Pila = p.LLenarPila(Pila, sc);
                    } else if (choise == 2) {
                        Cola = p.LLenarCola(Cola, sc);
                    } 
                    break;
                case 2:
                    if (choise == 1) {
                        p.MostrarPila(Pila);
                    } else if (choise == 2) {
                        p.MostrarCola(Cola);
                    } 
                    break;
                case 3:
                    if (choise == 1) {

                    } else if (choise == 2) {

                    } else {

                    }
                    break;
                case 4:
                    if (choise == 1) {

                    } else if (choise == 2) {

                    } else {

                    }
                    break;
                case 5:
                    System.out.println("Gracias por venir ");
                    seguir = false;
                    break;

                default:
                    System.out.println("home de 1 a 5 no joda");
                    break;
            }

        }
    }
}

