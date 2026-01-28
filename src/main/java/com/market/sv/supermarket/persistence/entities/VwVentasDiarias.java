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
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import java.io.Serializable;
import java.math.BigInteger;
import java.util.Date;

/**
 *
 * @author samuel
 */
@Entity
@Table(name = "vw_ventas_diarias")
@NamedQueries({
        @NamedQuery(name = "VwVentasDiarias.findAll", query = "SELECT v FROM VwVentasDiarias v"),
        @NamedQuery(name = "VwVentasDiarias.findByFecha", query = "SELECT v FROM VwVentasDiarias v WHERE v.fecha = :fecha"),
        @NamedQuery(name = "VwVentasDiarias.findByTotalVentas", query = "SELECT v FROM VwVentasDiarias v WHERE v.totalVentas = :totalVentas"),
        @NamedQuery(name = "VwVentasDiarias.findByMontoTotal", query = "SELECT v FROM VwVentasDiarias v WHERE v.montoTotal = :montoTotal") })
public class VwVentasDiarias implements Serializable {

    private static final long serialVersionUID = 1L;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Column(name = "total_ventas")
    private BigInteger totalVentas;
    @Column(name = "monto_total")
    private BigInteger montoTotal;

    public VwVentasDiarias() {
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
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
