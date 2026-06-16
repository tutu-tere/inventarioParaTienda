package com.clases;

public class Televisor extends ProductoElectrodomestico {
  // Inicializando atributos
  private int pulgadas;
  private String resoluncion;

  // Metodo constructor
  public Televisor(String nombre, double precio, int cantidadDisponible, int pulgadas, String resolucion) {
    super(nombre, precio, cantidadDisponible);
    this.pulgadas = pulgadas;
    this.resoluncion = resolucion;
  }

  // Getters y Setters
  public int getPulgadas() {
    return pulgadas;
  }

  public void setPulgadas(int pulgadas) {
    this.pulgadas = pulgadas;
  }

  public String getResoluncion() {
    return resoluncion;
  }

  public void setResoluncion(String resoluncion) {
    this.resoluncion = resoluncion;
  }

  @Override
  public void mostrarInformacion() {
    super.mostrarInformacion();
    System.out.println(", Pulgadas: " + pulgadas + ", Resolucion: " + resoluncion);
  }
}
