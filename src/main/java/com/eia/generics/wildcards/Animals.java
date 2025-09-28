package com.eia.generics.wildcards;
import com.eia.generics.domain.*; import java.util.List;
public final class Animals {
  private Animals(){}
  public static void feedAll(List<? extends Animal> animals){ for (Animal a : animals) a.hacerSonido(); }
  public static void adoptDogs(List<? super Perro> adoptees, List<? extends Perro> dogs){ adoptees.addAll(dogs); }
}