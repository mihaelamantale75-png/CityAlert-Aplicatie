package ro.feaa.cityalert.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "categorii")
public class Categoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nume;

    // Getteri și Setteri (obligatorii pentru Spring)
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNume() {
        return nume;
    }

    public void setNume(String nume) {
        this.nume = nume;
    }
}
