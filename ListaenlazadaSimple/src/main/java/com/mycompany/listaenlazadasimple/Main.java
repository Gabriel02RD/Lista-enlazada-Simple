package com.mycompany.listaenlazadasimple;



public class Main {
    public static void main(String[] args) {
        ListaenlazadaSimple lista = new ListaenlazadaSimple();

        System.out.println("Lista Enlazada Simple");

        
        
        // Insertar nodos
        lista.insertar(10);
        lista.insertar(20);
        lista.insertar(30);
        lista.insertar(40);
        lista.insertar(50);
        lista.mostrar();  

        
        
        // Tamaño
        System.out.println("Tamanio de la lista: " + lista.tamanio());

        
        // Buscar
        System.out.println("Buscar 30: " + lista.buscar(30));
        System.out.println("Buscar 50: " + lista.buscar(50));

        
        
        // Eliminar
        System.out.println("Eliminar 40");
        lista.eliminar(40);
        lista.mostrar();

        
        
        // Anatomia de nodos 
        System.out.println("Ver la anatomia del Nodo");
        Nodo n1 = new Nodo(100);
        Nodo n2 = new Nodo(200);
        Nodo n3 = new Nodo(300);
        n1.enlace = n2;
        n2.enlace = n3;

        System.out.println("n1.dato = " + n1.dato);
        System.out.println("n1.enlace = " + n1.enlace);         
        System.out.println("n1.enlace.enlace = " + n1.enlace.enlace); 
        System.out.println("Cadena: " + n1.dato + " -> " + n2.dato + " -> " + n3.dato + " -> null");
    }
}