package samplemongodb;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface Respository extends MongoRepository<Entity,Long> {
}
