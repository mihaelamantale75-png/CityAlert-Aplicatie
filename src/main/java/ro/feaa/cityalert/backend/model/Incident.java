package ro.feaa.cityalert.backend.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "incidente")
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "categorie_id")
    private Categoria categoria;

    @ManyToOne
    @JoinColumn(name = "utilizator_id")
    private UtilizatorAnonim utilizator;

    private String descriere;
    private Double latitudine;
    private Double longitudine;
    private String status = "RAPORTAT";

    @Column(name = "data_raportare", updatable = false)
    private LocalDateTime dataRaportare = LocalDateTime.now();

    // Getteri și Setteri
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public Categoria getCategoria() { return categoria; }
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    public UtilizatorAnonim getUtilizator() { return utilizator; }
    public void setUtilizator(UtilizatorAnonim utilizator) { this.utilizator = utilizator; }

    public String getDescriere() { return descriere; }
    public void setDescriere(String descriere) { this.descriere = descriere; }

    public Double getLatitudine() { return latitudine; }
    public void setLatitudine(Double latitudine) { this.latitudine = latitudine; }

    public Double getLongitudine() { return longitudine; }
    public void setLongitudine(Double longitudine) { this.longitudine = longitudine; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getDataRaportare() { return dataRaportare; }
    public void setDataRaportare(LocalDateTime dataRaportare) { this.dataRaportare = dataRaportare; }
}