package ec.edu.uce.avanzada.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Table(name = "escuderias")
@Entity
public class Escuderia {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "escu_id")
    private Integer id;
    @Column(name = "escu_nombre")
    private String nombre;
    @Column(name = "escu_pais")
    private String pais;

    @OneToMany(mappedBy = "escuderia",cascade =CascadeType.PERSIST,fetch = FetchType.EAGER)
    private List<Piloto> pilotos;


    @Override
    public String toString() {
        return "Escuderia [id=" + id + ", nombre=" + nombre + ", pais=" + pais + "]";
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

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public List<Piloto> getPilotos() {
        return pilotos;
    }

    public void setPilotos(List<Piloto> pilotos) {
        this.pilotos = pilotos;
    }
}
