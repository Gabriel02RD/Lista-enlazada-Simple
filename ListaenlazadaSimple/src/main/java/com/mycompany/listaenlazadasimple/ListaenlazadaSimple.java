package com.mycompany.listaenlazadasimple;


public class ListaenlazadaSimple {
    private Nodo cabeza;

    public ListaenlazadaSimple() {
        cabeza = null;
    }

    
    
    // Insertar al final
    public void insertar(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo actual = cabeza;
            while (actual.enlace != null) {
                actual = actual.enlace;
            }
            actual.enlace = nuevo;
        }
    }

    
    
    // Eliminar un dato
    public void eliminar(int dato) {
        if (cabeza == null) return;
        if (cabeza.dato == dato) {
            cabeza = cabeza.enlace;
            return;
        }
        Nodo anterior = cabeza;
        while (anterior.enlace != null && anterior.enlace.dato != dato) {
            anterior = anterior.enlace;
        }
        if (anterior.enlace != null) {
            anterior.enlace = anterior.enlace.enlace;
        }
    }

    
    
    // Buscar un dato
    public boolean buscar(int dato) {
        Nodo actual = cabeza;
        while (actual != null) {
            if (actual.dato == dato) return true;
            actual = actual.enlace;
        }
        return false;
    }

    
    
    // Mostrar la lista 
    public void mostrar() {
        if (cabeza == null) {
            System.out.println("Lista vacia");
            return;
        }
        Nodo actual = cabeza;
        System.out.print("Cabeza -> ");
        while (actual != null) {
            System.out.print(actual.dato + " -> ");
            actual = actual.enlace;
        }
        System.out.println("null");
    }

    
    
    // Tamaño de la lista 
    public int tamanio() {
        int contador = 0;
        Nodo actual = cabeza;
        while (actual != null) {
            contador++;
            actual = actual.enlace;   
        }
        return contador;
    }
}