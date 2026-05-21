/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model.Evaluasi;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;

/**
 *
 * @author Lab Informatika
 */
@Entity
@Table(name = "evaluasi")
@NamedQueries({
    @NamedQuery(name = "Evaluasi.findAll", query = "SELECT e FROM Evaluasi e"),
    @NamedQuery(name = "Evaluasi.findById", query = "SELECT e FROM Evaluasi e WHERE e.id = :id"),
    @NamedQuery(name = "Evaluasi.findByNama", query = "SELECT e FROM Evaluasi e WHERE e.nama = :nama"),
    @NamedQuery(name = "Evaluasi.findByDivisi", query = "SELECT e FROM Evaluasi e WHERE e.divisi = :divisi"),
    @NamedQuery(name = "Evaluasi.findByNilaiTarget", query = "SELECT e FROM Evaluasi e WHERE e.nilaiTarget = :nilaiTarget"),
    @NamedQuery(name = "Evaluasi.findByNilaiDisiplin", query = "SELECT e FROM Evaluasi e WHERE e.nilaiDisiplin = :nilaiDisiplin"),
    @NamedQuery(name = "Evaluasi.findByNilaiInovasi", query = "SELECT e FROM Evaluasi e WHERE e.nilaiInovasi = :nilaiInovasi"),
    @NamedQuery(name = "Evaluasi.findByNilaiAkhir", query = "SELECT e FROM Evaluasi e WHERE e.nilaiAkhir = :nilaiAkhir"),
    @NamedQuery(name = "Evaluasi.findByStatus", query = "SELECT e FROM Evaluasi e WHERE e.status = :status")})
public class Evaluasi implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @Column(name = "nama")
    private String nama;
    @Basic(optional = false)
    @Column(name = "divisi")
    private String divisi;
    @Basic(optional = false)
    @Column(name = "nilai_target")
    private double nilaiTarget;
    @Basic(optional = false)
    @Column(name = "nilai_disiplin")
    private double nilaiDisiplin;
    @Basic(optional = false)
    @Column(name = "nilai_inovasi")
    private double nilaiInovasi;
    @Basic(optional = false)
    @Column(name = "nilai_akhir")
    private double nilaiAkhir;
    @Basic(optional = false)
    @Column(name = "status")
    private String status;

    public Evaluasi() {
    }

    public Evaluasi(Integer id) {
        this.id = id;
    }

    public Evaluasi(Integer id, String nama, String divisi, double nilaiTarget, double nilaiDisiplin, double nilaiInovasi, double nilaiAkhir, String status) {
        this.id = id;
        this.nama = nama;
        this.divisi = divisi;
        this.nilaiTarget = nilaiTarget;
        this.nilaiDisiplin = nilaiDisiplin;
        this.nilaiInovasi = nilaiInovasi;
        this.nilaiAkhir = nilaiAkhir;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getDivisi() {
        return divisi;
    }

    public void setDivisi(String divisi) {
        this.divisi = divisi;
    }

    public double getNilaiTarget() {
        return nilaiTarget;
    }

    public void setNilaiTarget(double nilaiTarget) {
        this.nilaiTarget = nilaiTarget;
    }

    public double getNilaiDisiplin() {
        return nilaiDisiplin;
    }

    public void setNilaiDisiplin(double nilaiDisiplin) {
        this.nilaiDisiplin = nilaiDisiplin;
    }

    public double getNilaiInovasi() {
        return nilaiInovasi;
    }

    public void setNilaiInovasi(double nilaiInovasi) {
        this.nilaiInovasi = nilaiInovasi;
    }

    public double getNilaiAkhir() {
        return nilaiAkhir;
    }

    public void setNilaiAkhir(double nilaiAkhir) {
        this.nilaiAkhir = nilaiAkhir;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
