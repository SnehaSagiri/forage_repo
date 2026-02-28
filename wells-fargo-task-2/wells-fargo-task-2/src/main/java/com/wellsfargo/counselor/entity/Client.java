package com.wellsfargo.counselor.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long clientId;

    @Column(nullable = false)
    private String name;

    // One Client → One Portfolio
    @OneToOne(mappedBy = "client", cascade = CascadeType.ALL)
    private Portfolio portfolio;

    // Many Clients → One Advisor
    @ManyToOne
    @JoinColumn(name = "advisor_id")
    private Advisor advisor;

    public Client() {}

    public Client(Long clientId, String name, Portfolio portfolio, Advisor advisor) {
        this.clientId = clientId;
        this.name = name;
        this.portfolio = portfolio;
        this.advisor = advisor;
    }

    public Long getClientId() { return clientId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Portfolio getPortfolio() { return portfolio; }
    public void setPortfolio(Portfolio portfolio) { this.portfolio = portfolio; }

    public Advisor getAdvisor() { return advisor; }
    public void setAdvisor(Advisor advisor) { this.advisor = advisor; }
}