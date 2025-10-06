package com.mycompany.animal;
public class Animal implements Volador, Nadador {
@Override
public void Nadar(){
    System.out.println("Hola soy una animal y puedo nadar");
}
@Override
public void Volar(){
    System.out.println("Hola soy un animal  y puedo volar");
}
   
}
