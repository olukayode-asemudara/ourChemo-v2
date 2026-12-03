package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Manufacturer;
import ng.ourChemo.data.models.Medicine;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class InMemoryMedicineRepositoryTest {

    private MedicineRepository medicineRepository;

    @BeforeEach
    void setUp() {
        medicineRepository = new InMemoryMedicineRepository();
    }

    private Medicine buildMedicine(String brandName, String genericName) {
        return new Medicine(
                0,
                brandName,
                genericName,
                "500mg",
                "Tablet",
                new Manufacturer("Emzor"),
                "EMP2026001",
                LocalDate.of(2026, 1, 10),
                LocalDate.of(2028, 1, 10),
                new BigDecimal("500.00"),
                100
        );
    }

    @Test
    void testSaveAndFindById() {
        Medicine saved = medicineRepository.save(buildMedicine("Emzor Paracetamol", "Paracetamol"));

        assertEquals(1, saved.getId());
        assertEquals(1, medicineRepository.count());
        assertTrue(medicineRepository.findById(saved.getId()).isPresent());
    }

    @Test
    void testSearchMatchesPartialBrandAndGenericNameCaseInsensitively() {
        medicineRepository.save(buildMedicine("Emzor Paracetamol", "Paracetamol"));
        medicineRepository.save(buildMedicine("Panadol Extra", "Paracetamol"));
        medicineRepository.save(buildMedicine("Amoxil", "Amoxicillin"));

        List<Medicine> paraMatches = medicineRepository.searchByBrandOrGenericName("para");
        List<Medicine> panadolMatches = medicineRepository.searchByBrandOrGenericName("PANADOL");

        assertEquals(2, paraMatches.size());
        assertEquals(1, panadolMatches.size());
        assertEquals("Panadol Extra", panadolMatches.get(0).getBrandName());
    }

    @Test
    void testUpdateExistingMedicinePreservesCount() {
        Medicine saved = medicineRepository.save(buildMedicine("Emzor Paracetamol", "Paracetamol"));
        saved.setQuantityInStock(85);
        medicineRepository.save(saved);

        assertEquals(1, medicineRepository.count());
        assertEquals(85, medicineRepository.findById(saved.getId()).orElseThrow().getQuantityInStock());
    }

    @Test
    void testDeleteMedicineRemovesRecord() {
        Medicine saved = medicineRepository.save(buildMedicine("Emzor Paracetamol", "Paracetamol"));
        medicineRepository.delete(saved);

        assertEquals(0, medicineRepository.count());
        assertTrue(medicineRepository.findById(saved.getId()).isEmpty());
    }
}
