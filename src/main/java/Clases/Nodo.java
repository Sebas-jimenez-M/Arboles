/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Clases;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author sebai
 */
public class Nodo {
   String nombre;
    List<Nodo> hijos;

    public Nodo(String nombre) {
        this.nombre = nombre;
        this.hijos = new ArrayList<>() ;
    }
    public void agregarHIjo(Nodo hijo){
        this.hijos.add(hijo);
    }
    public void imprimirHijos(String Separador){
        System.out.println(Separador + "---" + this.nombre);
        for(Nodo hijo: hijos){
            hijo.imprimirHijos(Separador+"---");
        }
    }
    
}
