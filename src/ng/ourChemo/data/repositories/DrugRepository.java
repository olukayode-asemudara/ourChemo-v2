package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface DrugRepository extends MongoRepository<Drug, String> {
    Drug findByName(String drugName);
}
