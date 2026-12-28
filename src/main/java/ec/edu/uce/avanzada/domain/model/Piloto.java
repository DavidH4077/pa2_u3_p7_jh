package ec.edu.uce.avanzada.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Table(name = "pilotos")
@Entity
public class Piloto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "pilo_id")
    private Integer id;
    @Column(name = "pilo_nombre")
    private String nombre;
    @Column(name = "pilo_numero")
    private Integer numero;

    @ManyToOne
    @JoinColumn(name = "pilo_id_escuderia")
    private Escuderia escuderia;

    @Override
    public String toString() {
        return "Piloto [id=" + id + ", nombre=" + nombre + ", numero=" + numero + "]";
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public Escuderia getEscuderia() {
        return escuderia;
    }

    public void setEscuderia(Escuderia escuderia) {
        this.escuderia = escuderia;
    }

    
}
