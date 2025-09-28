package com.eia.generics.wildcards;
import java.util.List;
public final class Copier {
  private Copier(){}
  public static <T> void copy(List<? extends T> src, List<? super T> dst){ for (T t : src) dst.add(t); }
}