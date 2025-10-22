package com.mx.Tiendas_Productos.entidad;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TIENDAS")
@Data
@NoArgsConstructor
@AllArgsConstructor

public class Tienda {
	@Id
    private int numero;
    private String nombre;
    private String empresa;
    private String ciudad;
    private int codigoPostal;
    private String tamano;
    
    @ManyToMany(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinTable(
    		name = "TIENDAS_PRODUCTOS",
    		joinColumns = @JoinColumn(name = "NUMERO_TIENDA", referencedColumnName = "NUMERO"),
    		inverseJoinColumns = @JoinColumn(name = "CODIGO_PRODUCTO", referencedColumnName = "CODIGO_BARRAS")
    		)
    List<Producto>productos = new ArrayList<>();
}
