package org.example.cadastro;


import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;

@Entity
@Table(name="localizacao")
public class Localizacao  extends PanacheEntityBase {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public  long id;

    public  double latitude;

    public  double longitude;

}
