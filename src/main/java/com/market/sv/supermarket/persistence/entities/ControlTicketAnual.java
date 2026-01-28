/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.market.sv.supermarket.persistence.entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 *
 * @author samuel
 */
@Entity
@Table(name = "control_ticket_anual")
@NamedQueries({
        @NamedQuery(name = "ControlTicketAnual.findAll", query = "SELECT c FROM ControlTicketAnual c"),
        @NamedQuery(name = "ControlTicketAnual.findByAnio", query = "SELECT c FROM ControlTicketAnual c WHERE c.anio = :anio"),
        @NamedQuery(name = "ControlTicketAnual.findBySecuencia", query = "SELECT c FROM ControlTicketAnual c WHERE c.secuencia = :secuencia") })
public class ControlTicketAnual implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "anio")
    private Integer anio;
    @Basic(optional = false)
    @Column(name = "secuencia")
    private int secuencia;

    public ControlTicketAnual() {
    }

    public ControlTicketAnual(Integer anio) {
        this.anio = anio;
    }

    public ControlTicketAnual(Integer anio, int secuencia) {
        this.anio = anio;
        this.secuencia = secuencia;
    }

    public Integer getAnio() {
        return anio;
    }

    public void setAnio(Integer anio) {
        this.anio = anio;
    }

    public int getSecuencia() {
        return secuencia;
    }

    public void setSecuencia(int secuencia) {
        this.secuencia = secuencia;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (anio != null ? anio.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ControlTicketAnual)) {
            return false;
        }
        ControlTicketAnual other = (ControlTicketAnual) object;
        if ((this.anio == null && other.anio != null) || (this.anio != null && !this.anio.equals(other.anio))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.software.market.entities.ControlTicketAnual[ anio=" + anio + " ]";
    }

}
