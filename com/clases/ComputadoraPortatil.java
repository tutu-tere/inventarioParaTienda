package com.clases;

public class ComputadoraPortatil extends ProductoElectrodomestico {
  private String marca;
  private int memoriaRam;
  private String procesador;

  public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String marca, int memoriaRam,
      String procesador) {
    super(nombre, precio, cantidadDisponible);
    this.marca = marca;
    this.memoriaRam = memoriaRam;
    this.procesador = procesador;
  }

  public String getMarca() {
    return marca;
  }

  public void setMarca(String marca) {
    this.marca = marca;
  }

  public int getMemoriaRam() {
    return memoriaRam;
  }

  public void setMemoriaRam(int memoriaRam) {
    this.memoriaRam = memoriaRam;
  }

  public String getProcesador() {
    return procesador;
  }

  public void setProcesador(String procesador) {
    this.procesador = procesador;
  }

  @Override
  public void mostrarInformacion() {
    super.mostrarInformacion();
    System.out.println("Marca: " + marca + ", Memoria Ram: " + memoriaRam + ", Procesador: " + procesador);
  }

}
