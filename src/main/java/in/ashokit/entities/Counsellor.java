package in.ashokit.entities;

import java.util.List;
import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "counsellor")
public class Counsellor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer cid;
    private String name;
    private String email;
    private String pwd;
    private Long phno;

    /**
     * ADD 'orphanRemoval = true'.
     * This tells Hibernate that if an Enquiry is removed from this list,
     * it should be deleted from the database. This is the key to fixing the bug.
     */
    @OneToMany(mappedBy = "counsellor", cascade = CascadeType.ALL, fetch = FetchType.EAGER, orphanRemoval = true)
    private List<Enquiry> enquiries;
}