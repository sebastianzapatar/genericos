package com.eia.generics.basics;
import java.util.ArrayList; import java.util.EmptyStackException; import java.util.List;
public class Pila<T> {
  private final List<T> data = new ArrayList<>();
  public void push(T t){ data.add(t); }
  public T pop(){ if (data.isEmpty()) throw new EmptyStackException(); return data.remove(data.size()-1); }
  public T peek(){ if (data.isEmpty()) throw new EmptyStackException(); return data.get(data.size()-1); }
  public boolean isEmpty(){ return data.isEmpty(); }
  public String toString(){ return "Pila" + data; }
}