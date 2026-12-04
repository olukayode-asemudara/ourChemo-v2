package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Sale;

import java.util.List;
import java.util.Optional;

public interface SaleRepository {
    Sale save(Sale sale);

    Optional<Sale> findById(long id);

    List<Sale> findAll();

    long count();

    void deleteAll();
}
