package com.mycompany.mavenproject4;

public class Animal {
    private String nombre;
    private int edad;

    public Animal(String nombre, int edad) {
        this.nombre = nombre;
        this.edad = edad;
    }
    public void hacerSonido(){
        System.out.println("El animal hace un sonido");
    }
    public void mostrarInfo(){
        System.out.println("Nombre: "+this.nombre);
        System.out.println("Edad: "+this.edad);
    }
}








