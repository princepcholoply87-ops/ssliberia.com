package lr.smartschool.entity;
import jakarta.persistence.*; import lombok.*;
@Entity @Table(name="classes") @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class ClassRoom { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @ManyToOne(optional=false) private School school; @Column(nullable=false) private String name; private String gradeLevel; private String section; }
