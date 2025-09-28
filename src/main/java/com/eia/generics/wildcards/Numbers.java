package com.eia.generics.wildcards;
import java.util.List;
public final class Numbers {
  private Numbers(){}
  public static double average(List<? extends Number> list){
    double sum=0; for (Number n: list) sum+=n.doubleValue(); return list.isEmpty()?0:sum/list.size(); }
  public static void addZeros(List<? super Integer> list){ list.add(0); list.add(0); }
}