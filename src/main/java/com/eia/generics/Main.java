package com.eia.generics;
import com.eia.generics.basics.*; import com.eia.generics.methods.*; import com.eia.generics.wildcards.*; import com.eia.generics.domain.*;
import java.util.*; 
public class Main {
  public static void main(String[] args) {
    // basics
    Caja<String> cs = new Caja<>("Hola");
    Caja<Integer> ci = new Caja<>(7);
    System.out.println(cs + " | " + ci);
    Par<String,Integer> edad = new Par<>("Pedro", 25);
    Triple<String,Integer,Boolean> triple = new Triple<>("ok", 1, true);
    System.out.println(edad + " / " + triple);
    Pila<String> pila = new Pila<>();
    pila.push("A");
    pila.push("B");
    System.out.println(pila.pop());
    System.out.println(pila);
    // methods
    Integer[] arr = {1,2,3};
    Utils.swap(arr,0,2);
    System.out.println(Arrays.toString(arr));
    System.out.println("max = " + Utils.max(Arrays.asList(5,2,9,1)));
    System.out.println("map len = " + Utils.map(Arrays.asList("Ana","Luis"), String::length));
    System.out.println("countGreaterThan = " + Utils.countGreaterThan(Arrays.asList(1,4,6,2), 3));
    // wildcards
    Printer.printList(Arrays.asList("X","Y","Z"));
    System.out.println("avg = " + Numbers.average(Arrays.asList(2.5, 3.5, 4.0)));
    List<Number> nums = new ArrayList<>();
    Numbers.addZeros(nums);
    System.out.println(nums);
    List<Integer> src = Arrays.asList(7,8,9);
    List<Number> dst = new ArrayList<>();
    Copier.copy(src, dst);
    System.out.println(dst);
    // animals
    List<Perro> perros = Arrays.asList(new Perro(), new Perro());
    List<Gato> gatos = Arrays.asList(new Gato());
    Animals.feedAll(perros);
    Animals.feedAll(gatos);
    List<Animal> adopciones = new ArrayList<>();
    Animals.adoptDogs(adopciones, perros); System.out.println("adopciones = " + adopciones);
  }
}