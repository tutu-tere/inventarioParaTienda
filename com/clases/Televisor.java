package com.clases;

public class Televisor extends ProductoElectrodomestico {
  private int pulgadas;
  private int resoluncion;

  public Televisor(String nombre, double precio, int cantidadDisponible, int pulgadas, int resolucion) {
    super(nombre, precio, cantidadDisponible);
    this.pulgadas = pulgadas;
    this.resoluncion = resolucion;
  }

  @Override
  public void mostrarInformacion() {
    super.mostrarInformacion();
    System.out.println(", Pulgadas: " + pulgadas + ", Resolucion: " + resoluncion);
  }

}
