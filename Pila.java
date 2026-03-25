import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Pila {
    Scanner sc = new Scanner(System.in);

    Validaciones v = new Validaciones();

    public Stack<Obj> LLenarPila(Stack<Obj> p, Scanner sc) {
        boolean pregutar = true;

        while (pregutar) {
            Obj o = new Obj();
            System.out.println("Digite el numero");
            int numero = v.ValidarEntero(sc);
            o.setNumero(numero);
            p.push(o);
            System.out.println("desea continuar 1) si , 2) no");
            int opt = sc.nextInt();
            if (opt == 2) {
                pregutar = false;
            }
        }
        return p;
    }

    public Queue<Obj> LLenarCola(Queue<Obj> c, Scanner sc) {
        boolean pregutar = true;
        while (pregutar) {
            Obj o = new Obj();
            System.out.println("Digite el numero");
            int numero = v.ValidarEntero(sc);
            o.setNumero(numero);
            c.offer(o);
            System.out.println("desea continuar 1) si , 2) no");
            int opt = sc.nextInt();
            if (opt == 2) {
                pregutar = false;
            }
        }
        return c;
    }

    public void MostrarPila(Stack<Obj> p) {
        for (Obj o : p) {
            System.out.print(" " + o.getNumero());
        }
        System.out.println();
    }

    public void MostrarCola(Queue<Obj> c) {
        for (Obj o : c) {
            System.out.print(" " + o.getNumero());
        }
        System.out.println();
    }

    public Stack<Obj> Eliminar(Stack<Obj> p, int numero) {
        Stack<Obj> Auxp = new Stack<>();
        Validaciones v = new Validaciones();
        int opt = v.Pedirdato(numero, sc);
        boolean encontrado = true;
        if (opt == 1) {
            while (!p.isEmpty()) {
                if (p.peek().equals(numero)) {
                    p.pop();
                } else {
                    Auxp.push(p.pop());
                }
            }
        } else {

            while (!p.isEmpty()) {
                if (p.peek().equals(numero) && encontrado) {
                    p.pop();
                    encontrado = false;
                } else {
                    Auxp.push(p.pop());
                }

            }

        }

        while (!Auxp.isEmpty()) {
            p.push(Auxp.pop());
        }

        return p;
    }

}
