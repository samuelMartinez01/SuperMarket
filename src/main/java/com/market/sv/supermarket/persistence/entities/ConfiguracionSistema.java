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
@Table(name = "configuracion_sistema")
@NamedQueries({
        @NamedQuery(name = "ConfiguracionSistema.findAll", query = "SELECT c FROM ConfiguracionSistema c"),
        @NamedQuery(name = "ConfiguracionSistema.findByClave", query = "SELECT c FROM ConfiguracionSistema c WHERE c.clave = :clave"),
        @NamedQuery(name = "ConfiguracionSistema.findByValor", query = "SELECT c FROM ConfiguracionSistema c WHERE c.valor = :valor") })
public class ConfiguracionSistema implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "clave")
    private String clave;
    @Basic(optional = false)
    @Column(name = "valor")
    private String valor;

    public ConfiguracionSistema() {
    }

    public ConfiguracionSistema(String clave) {
        this.clave = clave;
    }

    public ConfiguracionSistema(String clave, String valor) {
        this.clave = clave;
        this.valor = valor;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    public String getValor() {
        return valor;
    }

    public void setValor(String valor) {
        this.valor = valor;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (clave != null ? clave.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof ConfiguracionSistema)) {
            return false;
        }
        ConfiguracionSistema other = (ConfiguracionSistema) object;
        if ((this.clave == null && other.clave != null) || (this.clave != null && !this.clave.equals(other.clave))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.software.market.entities.ConfiguracionSistema[ clave=" + clave + " ]";
    }

}
