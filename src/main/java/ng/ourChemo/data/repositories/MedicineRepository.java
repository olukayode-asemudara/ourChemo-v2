package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Medicine;

import java.util.List;
import java.util.Optional;

public interface MedicineRepository {
    Medicine save(Medicine medicine);

    Optional<Medicine> findById(long id);

    List<Medicine> findAll();

    List<Medicine> searchByBrandOrGenericName(String query);

    long count();

    void delete(Medicine medicine);

    void deleteAll();
}
