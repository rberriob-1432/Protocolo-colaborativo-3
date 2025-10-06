package com.mycompany.pato;
public class Pato implements Volador, Nadador {

    @Override
    public void Volar(){
        System.out.println("Hola soy un pato y estoy volando");
    }
    @Override
    public void Nadar(){
        System.out.println("Hola soy un pato y estoy nadando");
    }
    public static void main(String[] args) {
        System.out.println("Hello World!");
    }
}
