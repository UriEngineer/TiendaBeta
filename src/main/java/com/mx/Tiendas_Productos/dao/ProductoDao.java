package com.mx.Tiendas_Productos.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mx.Tiendas_Productos.entidad.Producto;

public interface ProductoDao extends JpaRepository<Producto, String> {

}
