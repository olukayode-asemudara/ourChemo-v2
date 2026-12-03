package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Medicine;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Repository
public class InMemoryMedicineRepository implements MedicineRepository {
    private final List<Medicine> medicines = new ArrayList<>();
    private long nextId = 0;

    @Override
    public Medicine save(Medicine medicine) {
        if (medicine.getId() == 0) {
            medicine.setId(++nextId);
            medicines.add(medicine);
            return medicine;
        }
        for (int i = 0; i < medicines.size(); i++) {
            if (medicines.get(i).getId() == medicine.getId()) {
                medicines.set(i, medicine);
                return medicine;
            }
        }
        if (medicine.getId() > nextId) {
            nextId = medicine.getId();
        }
        medicines.add(medicine);
        return medicine;
    }

    @Override
    public Optional<Medicine> findById(long id) {
        return medicines.stream()
                .filter(medicine -> medicine.getId() == id)
                .findFirst();
    }

    @Override
    public List<Medicine> findAll() {
        return new ArrayList<>(medicines);
    }

    @Override
    public List<Medicine> searchByBrandOrGenericName(String query) {
        if (query == null || query.trim().isEmpty()) {
            return findAll();
        }
        String normalized = query.trim().toLowerCase(Locale.ROOT);
        List<Medicine> matches = new ArrayList<>();
        for (Medicine medicine : medicines) {
            String brand = medicine.getBrandName() == null ? "" : medicine.getBrandName().toLowerCase(Locale.ROOT);
            String generic = medicine.getGenericName() == null ? "" : medicine.getGenericName().toLowerCase(Locale.ROOT);
            if (brand.contains(normalized) || generic.contains(normalized)) {
                matches.add(medicine);
            }
        }
        return matches;
    }

    @Override
    public long count() {
        return medicines.size();
    }

    @Override
    public void delete(Medicine medicine) {
        if (medicine == null) {
            return;
        }
        medicines.removeIf(existing -> existing.getId() == medicine.getId());
    }

    @Override
    public void deleteAll() {
        medicines.clear();
        nextId = 0;
    }
}
