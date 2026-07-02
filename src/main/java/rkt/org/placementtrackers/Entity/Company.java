package rkt.org.placementtrackers.Entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "companies")
public class Company {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private String name;
    private String location;
    private String eligibilityCriteria;
    private String packageOffered;
    private String jobRole;
    @OneToMany(mappedBy = "company")
    private List<Application> applications;

    @ManyToOne()
    @JoinColumn(name = "user_id")
    private User user;
}
