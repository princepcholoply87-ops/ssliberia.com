package lr.smartschool.entity;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDateTime;
@Entity @Table(name="schools") @Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class School { @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id; @Column(nullable=false,unique=true) private String schoolCode; @Column(nullable=false) private String name; private String address,county,city,phone,email,principalName,logoUrl; @Enumerated(EnumType.STRING) private SchoolStatus status=SchoolStatus.ACTIVE; private LocalDateTime createdAt,updatedAt; @PrePersist void create(){createdAt=updatedAt=LocalDateTime.now();} @PreUpdate void update(){updatedAt=LocalDateTime.now();} }
