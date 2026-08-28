package lr.smartschool.entity;
import jakarta.persistence.*; import lombok.*;
@Entity @Table(name="subjects") @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Subject { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @ManyToOne(optional=false) private School school; @Column(nullable=false) private String name; private String code; }
