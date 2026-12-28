package entities;

import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "machine")
@NamedNativeQuery(name = "findBetweenDateNative", query = "select * from machine where dateAchat between :d1 and :d2 order by id", resultClass = Machine.class)
@NamedQuery(name = "findBetweenDate", query = "from Machine where dateAchat between :d1 and :d2 order by id")
public class Machine {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(nullable = false)
    private String ref;
    @Temporal(TemporalType.DATE)
    @Column(nullable = false)
    private Date dateAchat;
    @ManyToOne(optional = false)
    @JoinColumn(name = "salle_id", nullable = false)
    private Salle salle;

    public Machine() {}
    public Machine(String ref, Date dateAchat, Salle salle) {
        this.ref = ref; this.dateAchat = dateAchat; this.salle = salle;
    }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getRef() { return ref; }
    public void setRef(String ref) { this.ref = ref; }
    public Date getDateAchat() { return dateAchat; }
    public void setDateAchat(Date dateAchat) { this.dateAchat = dateAchat; }
    public Salle getSalle() { return salle; }
    public void setSalle(Salle salle) { this.salle = salle; }
}
