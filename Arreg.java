/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Arreglos;

/**
 *
 * @author Lenovo
 */
import java.util.Scanner;
public class Arreg {
     static int tam, cont, opc;
    static String[] lista;

    // Constructor
    public Arreg(int tam) {
        Arreg.tam = tam;
        lista = new String[tam];
        cont = 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t;
        while (true) {
            System.out.print("Ingresa el tamanio del arreglo: ");
            String entrada = sc.nextLine();
            try {
                t = Integer.parseInt(entrada);
                if (t > 0) {
                    break;
                } else {
                    System.out.println("Tiene que ser mayor a 0");
                }
 } catch (NumberFormatException e) {
                System.out.println("Ingrese opcion valida");
            }
        }

        Arreg Arreg = new Arreg(t);

 do {
            System.out.println("1.-Agregar");
            System.out.println("2.-Eliminar");
            System.out.println("3.-Editar");
            System.out.println("4.-Mostrar");
            System.out.println("5.-Salir");

            String entrada = sc.nextLine();
            try {
                opc = Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Opcion invalida");
                continue;
            }

        switch (opc) {
                
                case 1: 
                    if (cont < tam) {
                        System.out.print("Valor a agregar: ");
                        String valor = sc.nextLine();
                        agregar(valor);
                    } else {
                        System.out.println("Lista llena");
                    }
                    break;
                 
                case 2: 
                    if (cont > 0) {
                        eliminar();
                    } else {
                        System.out.println("Lista esta vacia");
                    }
                    break;
                  
                case 3: 
                    if (cont > 0) {
                        try {
                            System.out.print("Editar posicion (0 - " + (cont - 1) + "): ");
                            int pos = Integer.parseInt(sc.nextLine());
                            if (pos >= 0 && pos < cont) {
                                System.out.print("Nuevo valor: ");
                                String nuevoValor = sc.nextLine();
                                editar(pos, nuevoValor);
                            } else {
                                System.out.println("Posicion invalida");
                            }
                        } catch (NumberFormatException e) {
                            System.out.println(" Ingresar numeros validos");
                        }
                    } else {
                        System.out.println("Lista vacia");
                    }
                    break;
                    
                    // Mostrar
                case 4: 
                    if (cont == 0) {
                        System.out.println("Lista vacia");
                    } else {
                        mostrar();
                    }
                    break;
                 // Salir
                case 5: 
                    System.out.println("Adios");
 break;

                default:
                    System.out.println("Opcion invalida");
            }
        } while (opc != 5);
    }

    // Métodos auxiliares
    public static void agregar(String valor) {
        lista[cont] = valor;
        System.out.println("Dato agregado correctamente: " + valor + " en posicion " + cont);
        cont++;
    }

    public static void eliminar() {
        System.out.println("Dato eliminado con exito: " + lista[0]);
        for (int i = 0; i < cont - 1; i++) {
            lista[i] = lista[i + 1];
        }
        lista[cont - 1] = null;
        cont--;
    }
public static void editar(int pos, String valor) {
        lista[pos] = valor;
        System.out.println("Posicion " + pos + " editada con: " + valor);
    }

    public static void mostrar() {
        System.out.println("Lista actualizada:");
        for (int i = 0; i < cont; i++) {
            System.out.println("[" + i + "] " + lista[i]);
        }
}
}
