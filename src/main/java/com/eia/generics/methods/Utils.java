package com.eia.generics.methods;
import java.util.*; import java.util.function.Function;
public final class Utils {
  private Utils(){}
  public static <T> void swap(T[] array, int i, int j){
    T tmp = array[i];
    array[i]=array[j];
    array[j]=tmp;
  }
  public static <T extends Comparable<? super T>> T max(List<T> list){
    T max = list.get(0);
    for (T t : list)
      if (t.compareTo(max) > 0) max = t;
    return max;
  }
  public static <T,R> List<R> map(List<T> list, Function<T,R> f){
    List<R> out = new ArrayList<>();
    for (T t : list)
      out.add(f.apply(t));
    return out;
  }
  public static <T> List<T> arrayToList(T[] array){
    return new ArrayList<>(Arrays.asList(array));
  }
  public static <T extends Comparable<? super T>> long countGreaterThan(List<T> list, T elem){
    return list.stream().filter(x -> x.compareTo(elem) > 0).count();
  }
}