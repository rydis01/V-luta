package Valuta.g5.database;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    private String password;

    public User() {}

    public User(String name, String password) { //Password är tillfälligt. Givetvis ska vi kryptera det.
        this.name = name;
        this.password = password;
    }

    // Getters och setters
    public Long getId() { return id; }
    public String getName() { return name; }
    public String getPassword() {return password; }
    public void setName(String name) { this.name = name; }
    public void setPassword(String password) {
        this.password = password;
    }
}