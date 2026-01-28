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
@Table(name = "vw_ventas_por_usuario")
@NamedQueries({
        @NamedQuery(name = "VwVentasPorUsuario.findAll", query = "SELECT v FROM VwVentasPorUsuario v"),
        @NamedQuery(name = "VwVentasPorUsuario.findByNombreCompleto", query = "SELECT v FROM VwVentasPorUsuario v WHERE v.nombreCompleto = :nombreCompleto"),
        @NamedQuery(name = "VwVentasPorUsuario.findByTotalVentas", query = "SELECT v FROM VwVentasPorUsuario v WHERE v.totalVentas = :totalVentas"),
        @NamedQuery(name = "VwVentasPorUsuario.findByMontoTotal", query = "SELECT v FROM VwVentasPorUsuario v WHERE v.montoTotal = :montoTotal") })
public class VwVentasPorUsuario implements Serializable {

    private static final long serialVersionUID = 1L;
    @Column(name = "nombre_completo")
    private String nombreCompleto;
    @Column(name = "total_ventas")
    private BigInteger totalVentas;
    @Column(name = "monto_total")
    private BigInteger montoTotal;

    public VwVentasPorUsuario() {
    }

    public String getNombreCompleto() {
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto) {
        this.nombreCompleto = nombreCompleto;
    }

    public BigInteger getTotalVentas() {
        return totalVentas;
    }

    public void setTotalVentas(BigInteger totalVentas) {
        this.totalVentas = totalVentas;
    }

    public BigInteger getMontoTotal() {
        return montoTotal;
    }

    public void setMontoTotal(BigInteger montoTotal) {
        this.montoTotal = montoTotal;
    }

}
