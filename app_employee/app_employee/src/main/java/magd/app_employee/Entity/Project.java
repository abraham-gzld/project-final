package magd.app_employee.Entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity 
@Getter 
@Setter 
@AllArgsConstructor 
@NoArgsConstructor 
@Table(name = "project")
public class Project {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name="project_id")
    private Integer projectId;
    @Column(name="project_name")
    private String projectName;

    @ManyToOne
    @JoinColumn(name="departament_id")
    private Departament departament;
}
