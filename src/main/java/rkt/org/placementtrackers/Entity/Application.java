package rkt.org.placementtrackers.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;


@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Table(name = "applications")
public class Application {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;
    private String applicationNumber;
    private LocalDate applicationDate;
    private String status;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    @OneToMany
    private List<Interview> interviews;

    @ManyToOne()
    @JoinColumn(name = "user_id")
    private User user;
}
