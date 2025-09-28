package com.eia.generics.wildcards;
import java.util.List;
public final class Printer {
  private Printer(){}
  public static void printList(List<?> list){ for (Object o : list) System.out.println(o); }
}