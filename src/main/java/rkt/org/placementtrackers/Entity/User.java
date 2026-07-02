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
@Table(name = "users")
public class User {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private Long id;

    private String userName;
    private String email;
    private String password;
    private String role;
    private String cgpa;
    @OneToMany(mappedBy = "user")
    private List<Company> company;

    @OneToMany(mappedBy = "user")
    private List<Interview> interview;

    @OneToMany(mappedBy = "user")
    private List<Application> application;

    @OneToMany(mappedBy = "user")
    private List<Notification> notification;


}
