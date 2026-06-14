package com.clases;

import java.util.ArrayList;

public class TiendaElectronica {
  private ArrayList<ProductoElectrodomestico> listaProductosElectrodomesticos = new ArrayList<>();

  public void agregarProducto(ProductoElectrodomestico producto) {
    listaProductosElectrodomesticos.add(producto);
  }

  public void mostrarProductos() {
    for (ProductoElectrodomestico producto : listaProductosElectrodomesticos) {
      producto.mostrarInformacion();
      System.out.println("-------------------------");
    }
  }

  public void buscarProducto(String nombre) {
    for (ProductoElectrodomestico producto : listaProductosElectrodomesticos) {
      if (producto.getNombre().equalsIgnoreCase(nombre)) {
        producto.mostrarInformacion();
        return;
      }
    }

    System.out.println("Producto no encontrado.");
  }

  public void realizarCompra(String nombre, int cantidad) {

    for (ProductoElectrodomestico producto : listaProductosElectrodomesticos) {

      if (producto.getNombre().equalsIgnoreCase(nombre)) {

        if (producto.getCantidadDisponible() == 0) {
          System.out.println("Producto agotado");
        } else if (producto.getCantidadDisponible() < cantidad) {
          System.out.println("No hay suficiente stock");
        } else {
          producto.setCantidadDisponible(
              producto.getCantidadDisponible() - cantidad);

          System.out.println("Compra realizada");
        }

        return;
      }
    }

    System.out.println("No tenemos ese producto");
  }

  public ArrayList<ProductoElectrodomestico> getListaProductosElectrodomesticos() {
    return listaProductosElectrodomesticos;
  }

  public void setListaProductosElectrodomesticos(ArrayList<ProductoElectrodomestico> listaProductosElectrodomesticos) {
    this.listaProductosElectrodomesticos = listaProductosElectrodomesticos;
  }
}
