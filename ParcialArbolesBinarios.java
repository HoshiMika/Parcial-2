// Clase principal del parcial
public class ParcialArbolesBinarios {

    // Clase Nodo para el árbol binario
    static class Nodo {
        int valor;
        Nodo izquierdo;
        Nodo derecho;

        public Nodo(int valor) {
            this.valor = valor;
            this.izquierdo = null;
            this.derecho = null;
        }
    }

    // Clase Árbol Binario de Búsqueda
    static class ArbolBST {
        private Nodo raiz;

        public ArbolBST() {
            this.raiz = null;
        }

        // EJERCICIO 1: Insertar valores
        public void insertar(int valor) {
            raiz = insertarRecursivo(raiz, valor);
        }

        private Nodo insertarRecursivo(Nodo nodo, int valor) {
            if (nodo == null) {
                return new Nodo(valor);
            }

            if (valor < nodo.valor) {
                nodo.izquierdo = insertarRecursivo(nodo.izquierdo, valor);
            } else if (valor > nodo.valor) {
                nodo.derecho = insertarRecursivo(nodo.derecho, valor);
            }

            return nodo;
        }

        // Recorrido PRE-ORDEN
        public void preOrden() {
            System.out.print("Recorrido Pre-Orden: ");
            preOrdenRecursivo(raiz);
            System.out.println();
        }

        private void preOrdenRecursivo(Nodo nodo) {
            if (nodo != null) {
                System.out.print(nodo.valor + " ");
                preOrdenRecursivo(nodo.izquierdo);
                preOrdenRecursivo(nodo.derecho);
            }
        }

        // EJERCICIO 1: Función recursiva para contar hojas
        public int contarHojas() {
            return contarHojasRecursivo(raiz);
        }

        private int contarHojasRecursivo(Nodo nodo) {
            if (nodo == null) {
                return 0;
            }
            if (nodo.izquierdo == null && nodo.derecho == null) {
                return 1;
            }
            return contarHojasRecursivo(nodo.izquierdo) + contarHojasRecursivo(nodo.derecho);
        }

        // EJERCICIO 2: Eliminar nodo
        public void eliminar(int valor) {
            raiz = eliminarRecursivo(raiz, valor);
        }

        private Nodo eliminarRecursivo(Nodo nodo, int valor) {
            if (nodo == null) {
                return null;
            }

            if (valor < nodo.valor) {
                nodo.izquierdo = eliminarRecursivo(nodo.izquierdo, valor);
            } else if (valor > nodo.valor) {
                nodo.derecho = eliminarRecursivo(nodo.derecho, valor);
            } else {
                // Caso 1: Nodo sin hijos (hoja)
                if (nodo.izquierdo == null && nodo.derecho == null) {
                    return null;
                }
                // Caso 2: Nodo con un solo hijo
                else if (nodo.izquierdo == null) {
                    return nodo.derecho;
                } else if (nodo.derecho == null) {
                    return nodo.izquierdo;
                }
                // Caso 3: Nodo con dos hijos
                else {
                    // Encontrar el sucesor inmediato (mínimo del subárbol derecho)
                    Nodo sucesor = encontrarMinimo(nodo.derecho);
                    // Reemplazar el valor del nodo a eliminar
                    nodo.valor = sucesor.valor;
                    // Eliminar el sucesor del subárbol derecho
                    nodo.derecho = eliminarRecursivo(nodo.derecho, sucesor.valor);
                }
            }
            return nodo;
        }

        private Nodo encontrarMinimo(Nodo nodo) {
            while (nodo.izquierdo != null) {
                nodo = nodo.izquierdo;
            }
            return nodo;
        }

        // Método auxiliar para mostrar el árbol (opcional)
        public void mostrarArbol() {
            System.out.print("Árbol actual (in-orden): ");
            inOrdenRecursivo(raiz);
            System.out.println();
        }

        private void inOrdenRecursivo(Nodo nodo) {
            if (nodo != null) {
                inOrdenRecursivo(nodo.izquierdo);
                System.out.print(nodo.valor + " ");
                inOrdenRecursivo(nodo.derecho);
            }
        }
    }

    // Método principal para probar la implementación
    public static void main(String[] args) {
        ArbolBST arbol = new ArbolBST();

        System.out.println("=== EJERCICIO 1 ===");

        // Insertar valores en orden: 42, 22, 62, 12, 32, 52, 72
        System.out.println("Insertando valores: 42, 22, 62, 12, 32, 52, 72");
        int[] valores = { 42, 22, 62, 12, 32, 52, 72 };
        for (int valor : valores) {
            arbol.insertar(valor);
        }

        // Mostrar árbol inicial
        arbol.mostrarArbol();

        // a) Recorrido pre-orden
        arbol.preOrden();

        // b) Contar hojas
        int cantidadHojas = arbol.contarHojas();
        System.out.println("Número de hojas en el árbol: " + cantidadHojas);

        // c) Insertar valor 25 y mostrar pre-orden actualizado
        System.out.println("\nInsertando valor 25...");
        arbol.insertar(25);
        System.out.println("Recorrido Pre-Orden después de insertar 25:");
        arbol.preOrden();

        System.out.println("\n=== EJERCICIO 2 ===");

        // Eliminar nodo con valor 22
        System.out.println("Eliminando nodo con valor 22...");
        arbol.eliminar(22);

        // Mostrar resultados después de eliminar
        arbol.mostrarArbol();
        System.out.println("Recorrido Pre-Orden después de eliminar 22:");
        arbol.preOrden();

        // Mostrar cantidad de hojas actualizada
        cantidadHojas = arbol.contarHojas();
        System.out.println("Número de hojas actual: " + cantidadHojas);
    }
}