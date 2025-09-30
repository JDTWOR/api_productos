package com.adso.api_productos.service;

import com.adso.api_productos.entity.Producto;
import com.adso.api_productos.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoService {
    @Autowired
    public ProductoRepository productoRepository;

    public void crearAprendiz(Producto producto){
        productoRepository.save(producto);
    }

    public List<Producto> obtenerApprendices(){
        return productoRepository.findAll();
    }

    public Producto burcarPorId(Long id){
        return productoRepository.findById(id).orElse(null);
    }

    public void eliminarAprendiz(Long id){
        productoRepository.deleteById(id);
    }

    public Producto actualizarAprendiz(Long id, Producto producto){
        producto.setId(id);
        return productoRepository.save(producto);
    }


}
