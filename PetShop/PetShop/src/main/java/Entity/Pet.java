package Entity;

import Model.Epecie;
import Model.Status;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Table(name = "pet")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Pet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pet")
    private long id;

    @Column(name = "nome_pet")
    private String name;
    @Column(name = "especie_pet")
    private Epecie epecie;
    @Column(name = "status_pet")
    private Status status;

}

