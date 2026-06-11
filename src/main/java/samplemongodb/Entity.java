package samplemongodb;


import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "employees")
@Getter
@Setter
public class Entity {

    @Id
    private Long id;
    private String name;
    private String email;
    private double salary;
}
