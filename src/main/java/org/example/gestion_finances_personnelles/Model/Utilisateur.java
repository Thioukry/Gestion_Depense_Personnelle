package org.example.gestion_finances_personnelles.Model;
import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "utilisateurs")
public class Utilisateur {
    @Id
        @GeneratedValue(strategy = GenerationType.IDENTITY)
        private Long id;

        @Column(nullable = false, unique = true)
        private String email;

        @Column(nullable = false)
        private String motDePasse;

        @Column(nullable = false)
        private String nomAffichage;

        @Column(nullable = false)
        private String devise = "CFA";

       private Double budget = 0.0;

        @OneToMany(mappedBy = "utilisateur", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
        private List<Depense> depenses;

        @OneToMany(mappedBy = "utilisateur", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
        private List<Categorie> categories;


        public Utilisateur(String email, String motDePasseHache, String nom, String devise) {}

        public Utilisateur(String email, String motDePasse, String nomAffichage, String devise,Double budget) {
            this.email = email;
            this.motDePasse = motDePasse;
            this.nomAffichage = nomAffichage;
            this.devise = devise;
            this.budget = budget;
        }

    public Utilisateur() {

    }

    public Long getId() {
            return id;
        }
        public void setId(Long id) {
            this.id = id;
        }
        public String getEmail() {
            return email;
        }
        public void setEmail(String email) {
            this.email = email;
        }
        public String getMotDePasse() {
            return motDePasse;
        }
        public void setMotDePasse(String motDePasse) {
            this.motDePasse = motDePasse;
        }
        public String getNomAffichage() {
            return nomAffichage;
        }
        public void setNomAffichage(String nomAffichage) {
            this.nomAffichage = nomAffichage;
        }
        public String getDevise() {
            return devise;
        }
        public void setDevise(String devise) {
            this.devise = devise;
        }
        public Double getBudget() {
        return budget;
        }
        public void setBudget(Double budget) {
        this.budget = budget;
    }

}
