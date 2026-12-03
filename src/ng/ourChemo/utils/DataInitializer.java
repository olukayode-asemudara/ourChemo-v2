package ng.ourChemo.utils;

import ng.ourChemo.data.models.Manufacturer;
import ng.ourChemo.data.models.Medicine;
import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.MedicineRepository;
import ng.ourChemo.data.repositories.UserRepository;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;

@Component
public class DataInitializer {

    private final UserRepository userRepository;
    private final MedicineRepository medicineRepository;

    public DataInitializer(UserRepository userRepository, MedicineRepository medicineRepository) {
        this.userRepository = userRepository;
        this.medicineRepository = medicineRepository;
    }

    public void seedIfEmpty() {
        if (userRepository.count() == 0) {
            userRepository.save(new User(0, "Olukayode Asemudara", "kayus", "password123", false));
            userRepository.save(new User(0, "Adaobi Okafor", "adaobi", "pharma123", false));
        }

        if (medicineRepository.count() == 0) {
            medicineRepository.save(new Medicine(
                    0, "Emzor Paracetamol", "Paracetamol", "500mg", "Tablet",
                    new Manufacturer("Emzor"), "EMP2026001",
                    LocalDate.of(2026, 1, 10), LocalDate.of(2028, 1, 10),
                    new BigDecimal("500.00"), 100
            ));
            medicineRepository.save(new Medicine(
                    0, "Panadol Children Syrup", "Paracetamol", "120mg/5ml", "Syrup",
                    new Manufacturer("GSK"), "GSK2026014",
                    LocalDate.of(2026, 2, 1), LocalDate.of(2028, 2, 1),
                    new BigDecimal("1800.00"), 40
            ));
            medicineRepository.save(new Medicine(
                    0, "Amoxil", "Amoxicillin", "500mg", "Capsule",
                    new Manufacturer("GSK"), "AMX2026003",
                    LocalDate.of(2026, 1, 20), LocalDate.of(2028, 1, 20),
                    new BigDecimal("3000.00"), 60
            ));
            medicineRepository.save(new Medicine(
                    0, "Emzor Vitamin C", "Ascorbic Acid", "1000mg", "Tablet",
                    new Manufacturer("Emzor"), "EVC2026008",
                    LocalDate.of(2026, 3, 5), LocalDate.of(2028, 3, 5),
                    new BigDecimal("1000.00"), 80
            ));
            medicineRepository.save(new Medicine(
                    0, "Brustan Ibuprofen", "Ibuprofen", "400mg", "Tablet",
                    new Manufacturer("Fidson"), "FID2026021",
                    LocalDate.of(2026, 2, 15), LocalDate.of(2028, 2, 15),
                    new BigDecimal("1200.00"), 50
            ));
        }
    }
}
