/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.market.sv.supermarket.persistence.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.math.BigInteger;

/**
 *
 * @author samuel
 */
@Entity
@Table(name = "vw_productos_mas_vendidos")
@NamedQueries({
        @NamedQuery(name = "VwProductosMasVendidos.findAll", query = "SELECT v FROM VwProductosMasVendidos v"),
        @NamedQuery(name = "VwProductosMasVendidos.findByNombre", query = "SELECT v FROM VwProductosMasVendidos v WHERE v.nombre = :nombre"),
        @NamedQuery(name = "VwProductosMasVendidos.findByCantidadVendida", query = "SELECT v FROM VwProductosMasVendidos v WHERE v.cantidadVendida = :cantidadVendida"),
        @NamedQuery(name = "VwProductosMasVendidos.findByTotalGenerado", query = "SELECT v FROM VwProductosMasVendidos v WHERE v.totalGenerado = :totalGenerado") })
public class VwProductosMasVendidos implements Serializable {

    private static final long serialVersionUID = 1L;
    @Column(name = "nombre")
    private String nombre;
    @Column(name = "cantidad_vendida")
    private BigInteger cantidadVendida;
    @Column(name = "total_generado")
    private BigInteger totalGenerado;

    public VwProductosMasVendidos() {
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigInteger getCantidadVendida() {
        return cantidadVendida;
    }

    public void setCantidadVendida(BigInteger cantidadVendida) {
        this.cantidadVendida = cantidadVendida;
    }

    public BigInteger getTotalGenerado() {
        return totalGenerado;
    }

    public void setTotalGenerado(BigInteger totalGenerado) {
        this.totalGenerado = totalGenerado;
    }

}
