package assignment2.jpa;

import jakarta.persistence.*;

@Entity
@Table(name = "species", schema = "vetclinic")
public class Species {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "species_id", nullable = false)
    private Integer id;

    @Column(name = "species_name")
    private String speciesName;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getSpeciesName() {
        return speciesName;
    }

    public void setSpeciesName(String speciesName) {
        this.speciesName = speciesName;
    }

}