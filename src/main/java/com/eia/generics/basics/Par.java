package com.eia.generics.basics;
public class Par<K,V> {
  private final K clave;
  private final V valor;
  public Par(K clave, V valor){
    this.clave = clave;
    this.valor = valor;
  }
  public K getClave(){
    return clave;
  }
  public V getValor(){
    return valor;
  }
  public String toString(){
    return "Par(" + clave + "," + valor + ")";
  }
}