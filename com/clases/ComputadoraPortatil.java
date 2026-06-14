package com.clases;

public class ComputadoraPortatil extends ProductoElectrodomestico {
  private String numeroSerie;
  private int memoriaRAM;
  private String marca;

  public ComputadoraPortatil(String nombre, double precio, int cantidadDisponible, String numeroSerie, int memoriaRAM, String marca) {
    super(nombre, precio, cantidadDisponible);
    this.numeroSerie = numeroSerie;
    this.memoriaRAM = memoriaRAM;
    this.marca = marca;
  }

  @Override
  public void mostrarInformacion() {
    super.mostrarInformacion();
    System.out.println("Número de Serie: " + numeroSerie);
    System.out.println("Memoria RAM: " + memoriaRAM + "GB");
    System.out.println("Marca: " + marca);
  }

  public String getNumeroSerie() {
    return numeroSerie;
  }

  public void setNumeroSerie(String numeroSerie) {
    this.numeroSerie = numeroSerie;
  }

  public int getMemoriaRAM() {
    return memoriaRAM;
  }

  public void setMemoriaRAM(int memoriaRAM) {
    this.memoriaRAM = memoriaRAM;
  }

  public String getMarca() {
    return marca;
  }

  public void setMarca(String marca) {
    this.marca = marca;
  }
}
