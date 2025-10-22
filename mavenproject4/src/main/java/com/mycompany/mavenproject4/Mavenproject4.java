package com.mycompany.mavenproject4;

import java.util.ArrayList;

public class Mavenproject4 {

    public static void main(String[] args) {
        ArrayList<Animal> veterinaria = new ArrayList<>();
        Dog perro = new Dog("Pepito",4);
        Cat gato = new Cat("Michi",6);
        Bird pajaro = new Bird("Lucas",3);
        Fish pez = new Fish("Nemo",1);
        agregarAnimal(perro, veterinaria);
        agregarAnimal(gato, veterinaria);
        agregarAnimal(pajaro, veterinaria);
        agregarAnimal(pez, veterinaria);
        
        mostrarAnimales(veterinaria);
        
        perro.correr();
        gato.aranar();
        pajaro.volar();
        pez.nadar();
    }
    public static void mostrarAnimales(ArrayList<Animal> animales){
        for(Animal an: animales){
            an.mostrarInfo();
            an.hacerSonido();  
            System.out.println("----------");
        }
    }
     public static void agregarAnimal(Animal a, ArrayList<Animal> animales){
        animales.add(a);
        System.out.println("Se registro correctamente");
    }
}
