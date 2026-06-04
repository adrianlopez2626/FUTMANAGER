package com.futmanager.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cartas")
public class CartaFut {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "jugador_id", nullable = false, unique = true)
    private Jugador jugador;

    @Column(nullable = false)
    private String version; // e.g., "Gold", "Icon", "Team of the Year"

    @Column(nullable = false)
    private Integer rating;

    private Integer pac;
    private Integer sho;
    private Integer pas;
    private Integer dri;
    private Integer def;
    private Integer phy;

    public CartaFut() {}

    public CartaFut(Jugador jugador, String version, Integer rating, Integer pac, Integer sho, Integer pas, Integer dri, Integer def, Integer phy) {
        this.jugador = jugador;
        this.version = version;
        this.rating = rating;
        this.pac = pac;
        this.sho = sho;
        this.pas = pas;
        this.dri = dri;
        this.def = def;
        this.phy = phy;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Jugador getJugador() { return jugador; }
    public void setJugador(Jugador jugador) { this.jugador = jugador; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public Integer getPac() { return pac; }
    public void setPac(Integer pac) { this.pac = pac; }

    public Integer getSho() { return sho; }
    public void setSho(Integer sho) { this.sho = sho; }

    public Integer getPas() { return pas; }
    public void setPas(Integer pas) { this.pas = pas; }

    public Integer getDri() { return dri; }
    public void setDri(Integer dri) { this.dri = dri; }

    public Integer getDef() { return def; }
    public void setDef(Integer def) { this.def = def; }

    public Integer getPhy() { return phy; }
    public void setPhy(Integer phy) { this.phy = phy; }
}
