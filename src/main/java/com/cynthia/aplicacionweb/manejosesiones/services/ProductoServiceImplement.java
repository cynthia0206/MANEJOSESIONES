package com.cynthia.aplicacionweb.manejosesiones.services;

import com.cynthia.aplicacionweb.manejosesiones.models.Producto;

import java.util.ArrayList;
import java.util.List;

public class ProductoServiceImplement implements ProductoService {
    @Override
    public List<Producto> listar() {
        List<Producto> productos = new ArrayList<>();
        productos.add(new Producto(1, "Laptop", "Electrónica", 999.99));
        productos.add(new Producto(2, "Mouse", "Accesorios", 25.50));
        productos.add(new Producto(3, "Teclado", "Accesorios", 75.00));
        productos.add(new Producto(4, "Monitor", "Electrónica", 299.99));
        productos.add(new Producto(5, "Webcam", "Accesorios", 89.99));
        return productos;
    }
}
