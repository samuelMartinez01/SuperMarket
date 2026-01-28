/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.market.sv.supermarket.persistence.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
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
@Table(name = "auditoria_ventas")
@NamedQueries({
        @NamedQuery(name = "AuditoriaVentas.findAll", query = "SELECT a FROM AuditoriaVentas a"),
        @NamedQuery(name = "AuditoriaVentas.findByIdLog", query = "SELECT a FROM AuditoriaVentas a WHERE a.idLog = :idLog"),
        @NamedQuery(name = "AuditoriaVentas.findByIdVenta", query = "SELECT a FROM AuditoriaVentas a WHERE a.idVenta = :idVenta"),
        @NamedQuery(name = "AuditoriaVentas.findByAccion", query = "SELECT a FROM AuditoriaVentas a WHERE a.accion = :accion"),
        @NamedQuery(name = "AuditoriaVentas.findByUsuarioBd", query = "SELECT a FROM AuditoriaVentas a WHERE a.usuarioBd = :usuarioBd"),
        @NamedQuery(name = "AuditoriaVentas.findByFecha", query = "SELECT a FROM AuditoriaVentas a WHERE a.fecha = :fecha") })
public class AuditoriaVentas implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id_log")
    private Long idLog;
    @Column(name = "id_venta")
    private BigInteger idVenta;
    @Column(name = "accion")
    private String accion;
    @Column(name = "usuario_bd")
    private String usuarioBd;
    @Column(name = "fecha")
    @Temporal(TemporalType.TIMESTAMP)
    private Date fecha;

    public AuditoriaVentas() {
    }

    public AuditoriaVentas(Long idLog) {
        this.idLog = idLog;
    }

    public Long getIdLog() {
        return idLog;
    }

    public void setIdLog(Long idLog) {
        this.idLog = idLog;
    }

    public BigInteger getIdVenta() {
        return idVenta;
    }

    public void setIdVenta(BigInteger idVenta) {
        this.idVenta = idVenta;
    }

    public String getAccion() {
        return accion;
    }

    public void setAccion(String accion) {
        this.accion = accion;
    }

    public String getUsuarioBd() {
        return usuarioBd;
    }

    public void setUsuarioBd(String usuarioBd) {
        this.usuarioBd = usuarioBd;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (idLog != null ? idLog.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof AuditoriaVentas)) {
            return false;
        }
        AuditoriaVentas other = (AuditoriaVentas) object;
        if ((this.idLog == null && other.idLog != null) || (this.idLog != null && !this.idLog.equals(other.idLog))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.software.market.entities.AuditoriaVentas[ idLog=" + idLog + " ]";
    }

}
