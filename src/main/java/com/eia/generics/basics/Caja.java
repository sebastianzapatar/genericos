package com.eia.generics.basics;
public class Caja<T> {
  private T contenido;
  public Caja(T contenido){
    this.contenido = contenido;
  }
  public T getContenido(){
    return contenido;
  }
  public void setContenido(T contenido){
    this.contenido = contenido;
  }
  public String toString(){
    return "Caja[" + contenido + "]";
  }
}