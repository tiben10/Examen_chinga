/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dto;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

/**
 *
 * @author Carlos
 */
@Entity
@Table(name = "usuario_test")
@NamedQueries({
    @NamedQuery(name = "UsuarioTest.findAll", query = "SELECT u FROM UsuarioTest u"),
    @NamedQuery(name = "UsuarioTest.findByCodiUsua", query = "SELECT u FROM UsuarioTest u WHERE u.codiUsua = :codiUsua"),
    @NamedQuery(name = "UsuarioTest.findByNombUsua", query = "SELECT u FROM UsuarioTest u WHERE u.nombUsua = :nombUsua"),
    @NamedQuery(name = "UsuarioTest.findByPassUsua", query = "SELECT u FROM UsuarioTest u WHERE u.passUsua = :passUsua")})
public class UsuarioTest implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @NotNull
    @Column(name = "codiUsua")
    private Integer codiUsua;
    @Size(max = 20)
    @Column(name = "nombUsua")
    private String nombUsua;
    @Size(max = 50)
    @Column(name = "passUsua")
    private String passUsua;

    public UsuarioTest() {
    }

    public UsuarioTest(Integer codiUsua) {
        this.codiUsua = codiUsua;
    }

    public Integer getCodiUsua() {
        return codiUsua;
    }

    public void setCodiUsua(Integer codiUsua) {
        this.codiUsua = codiUsua;
    }

    public String getNombUsua() {
        return nombUsua;
    }

    public void setNombUsua(String nombUsua) {
        this.nombUsua = nombUsua;
    }

    public String getPassUsua() {
        return passUsua;
    }

    public void setPassUsua(String passUsua) {
        this.passUsua = passUsua;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (codiUsua != null ? codiUsua.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof UsuarioTest)) {
            return false;
        }
        UsuarioTest other = (UsuarioTest) object;
        if ((this.codiUsua == null && other.codiUsua != null) || (this.codiUsua != null && !this.codiUsua.equals(other.codiUsua))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "dto.UsuarioTest[ codiUsua=" + codiUsua + " ]";
    }
    
}
