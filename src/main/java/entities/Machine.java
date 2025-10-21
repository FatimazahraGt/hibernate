package entities;

import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "machine")
@NamedNativeQuery(
        name = "Machine.findBetweenDateNative",
        query = "SELECT * FROM machine WHERE dateAchat BETWEEN :d1 AND :d2",
        resultClass = Machine.class
)
@NamedQuery(
        name = "Machine.findBetweenDate",
        query = "FROM Machine m WHERE m.dateAchat BETWEEN :d1 AND :d2"
)
public class Machine {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String ref;

    @Temporal(TemporalType.DATE)
    private Date dateAchat;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "salle_id")
    private Salle salle;

    // === Constructeurs ===
    public Machine() {}

    public Machine(String ref, Date dateAchat, Salle salle) {
        this.ref = ref;
        this.dateAchat = dateAchat;
        this.salle = salle;
    }

    // === Getters et Setters ===
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getRef() {
        return ref;
    }

    public void setRef(String ref) {
        this.ref = ref;
    }

    public Date getDateAchat() {
        return dateAchat;
    }

    public void setDateAchat(Date dateAchat) {
        this.dateAchat = dateAchat;
    }

    public Salle getSalle() {
        return salle;
    }

    public void setSalle(Salle salle) {
        this.salle = salle;
    }

    @Override
    public String toString() {
        return "Machine [id=" + id + ", ref=" + ref + ", dateAchat=" + dateAchat + "]";
    }
}
