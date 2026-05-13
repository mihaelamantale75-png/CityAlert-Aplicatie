package ro.feaa.cityalert.backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "utilizatori_anonimi")
public class UtilizatorAnonim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "dispozitiv_token", unique = true, nullable = false)
    private String dispozitivToken;

    // Getteri și Setteri
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getDispozitivToken() { return dispozitivToken; }
    public void setDispozitivToken(String dispozitivToken) { this.dispozitivToken = dispozitivToken; }
}
