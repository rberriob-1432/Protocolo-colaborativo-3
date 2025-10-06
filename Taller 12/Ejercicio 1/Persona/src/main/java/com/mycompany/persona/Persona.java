package com.mycompany.persona;
public class Persona implements Hablador, Trabajador {
@Override
public void Hablar(){
    System.out.println("Hola soy una persona y soy  hablador"); 
}
@Override
public void Trabajar(){
    System.out.println("Hola soy una persona y soy trabajador");
}
    
    }

