public class evaluacion_diagnostica {
    static class Nodo {
        int valor;
        Nodo p1; 
        Nodo p2; 
        Nodo p3; 

        public Nodo(int valor) {
            this.valor = valor;
            this.p1 = null;
            this.p2 = null;
            this.p3 = null;
        }
    }
        //primero se declaran los nodos del head
    public static void main(String[] args) {
        Nodo nodo20 = new Nodo(20);
        Nodo nodo23 = new Nodo(23);
        Nodo nodo19 = new Nodo(19);
        Nodo nodo57 = new Nodo(57);
        Nodo nodo67 = new Nodo(67);
        Nodo nodo99 = new Nodo(99);

        //se empiezan a conectar los nodos al head inicial para darles sentidos 
        Nodo head = nodo20;

        //son los hijos del nodo head
        head.p1 = nodo23; 
        head.p2 = nodo19; 
        head.p3 = null;   

        // son los hijos del nodo 23
        nodo23.p1 = null;
        nodo23.p2 = nodo57; 
        nodo23.p3 = null;

        // son los hijos del nodo 19
        nodo19.p1 = null;
        nodo19.p2 = null; 
        nodo19.p3 = nodo67; // sirve para seguir del nnodo 67 a sus nodos hijos (p3)

        // son los hijos del nodo 67
        nodo67.p1 = null;
        nodo67.p2 = nodo99; 
        nodo67.p3 = null;


        //empieza la ronda de preguntas buscabdo los resultados dentro del arbol
        System.out.println("--- Buscando el nodo 99 ---");
        Nodo actual = head; 
        //primera pregunta partiendo desde el nodo inicial con valor de 20
        if (actual.p2 != null) {
            System.out.println("Tomando el camino central desde " + actual.valor);
            actual = actual.p2;
            
            // es el camino al nodo hijo 19
            if (actual.p3 != null) {
                System.out.println("Tomando el camino inferior desde " + actual.valor);
                actual = actual.p3; 
                
                //es el camino para el noo hijo de valor 67
                if (actual.p2 != null) {
                    actual = actual.p2; 
                    System.out.println("¡Llegamos! El valor encontrado es: " + actual.valor);
                } else {
                    System.out.println("Fallo en el último paso: El camino estaba vacío (null).");
                }
            } else {
                System.out.println("Fallo en el segundo paso: El camino estaba vacío (null).");
            }
        } else {
            System.out.println("Fallo en el primer paso: El camino estaba vacío (null).");
        }


        System.out.println("\n--- Buscando el nodo 57 ---");
        actual = head; 
        // Primera pregunta: camino superior desde el 20
        if (actual.p1 != null) {
            System.out.println("Tomando el camino superior desde " + actual.valor);
            actual = actual.p1;
            if (actual.p2 != null) {
                System.out.println("Tomando el camino central desde " + actual.valor);
                actual = actual.p2;
                System.out.println("¡Llegamos! El valor encontrado es: " + actual.valor);
            } else {
                System.out.println("Fallo en el segundo paso: El camino estaba vacío (null).");
            }
        } else {
            System.out.println("Fallo en el primer paso: El camino estaba vacío (null).");
        }
    }
}
