package com;
import com.clases.ComputadoraPortatil;
import com.clases.Televisor;
import com.clases.TiendaElectronica;

public class Aplicacion {

  public static void main(String[] args) {

    TiendaElectronica tienda = new TiendaElectronica();

    Televisor tv1 = new Televisor(
        "Samsung QLED",
        800000,
        10,
        "55 pulgadas",
        4);

    Televisor tv2 = new Televisor(
        "LG OLED",
        950000,
        5,
        "35 pulgadas",
        8);

    ComputadoraPortatil pc1 = new ComputadoraPortatil(
        "Notebook Gamer",
        1200000,
        7,
        "ABC123",
        16,
        "Dell");

    ComputadoraPortatil pc2 = new ComputadoraPortatil(
        "MacBook Air",
        1500000,
        3,
        "XYZ789",
        8,
        "Apple");

    tienda.agregarProducto(tv1);
    tienda.agregarProducto(tv2);
    tienda.agregarProducto(pc1);
    tienda.agregarProducto(pc2);

    tienda.realizarCompra("Samsung QLED", 2);
    tienda.realizarCompra("Notebook Gamer", 1);

    tienda.mostrarProductos();
  }
}