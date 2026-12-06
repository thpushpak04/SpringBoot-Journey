package pro.pushpak.JPaRelationships.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter                       // lombok dependency will make getter,setter,no args constructor and all args constructor
@Setter
@NoArgsConstructor
@AllArgsConstructor

@Entity
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToOne//(optional = false) //showing not null to Java
    @JoinColumn(
            name = "dept_id"
            //nullable = false    // showing not null to SQL
    )
    private Department department;
}
