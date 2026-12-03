package ng.ourChemo.services;

import ng.ourChemo.data.repositories.InMemoryMedicineRepository;
import ng.ourChemo.data.repositories.MedicineRepository;
import ng.ourChemo.dtos.requests.CreateMedicineRequest;
import ng.ourChemo.dtos.requests.DeleteMedicineRequest;
import ng.ourChemo.dtos.requests.SearchMedicineRequest;
import ng.ourChemo.dtos.requests.UpdateMedicineRequest;
import ng.ourChemo.dtos.responses.MedicineResponse;
import ng.ourChemo.exceptions.MedicineNotFoundException;
import ng.ourChemo.exceptions.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MedicineServiceImplTest {

    private MedicineRepository medicineRepository;
    private MedicineService medicineService;

    @BeforeEach
    void setUp() {
        medicineRepository = new InMemoryMedicineRepository();
        medicineService = new MedicineServiceImpl(medicineRepository);
    }

    private CreateMedicineRequest buildCreateRequest(String brandName, String genericName, String price, int stock) {
        return new CreateMedicineRequest(
                brandName,
                genericName,
                "500mg",
                "Tablet",
                "Emzor",
                "EMP2026001",
                LocalDate.of(2026, 1, 10),
                LocalDate.of(2028, 1, 10),
                new BigDecimal(price),
                stock
        );
    }

    @Test
    void testCreateAndGetMedicineByIdReturnsAllPrdDetails() {
        MedicineResponse created = medicineService.createMedicine(
                buildCreateRequest("Emzor Paracetamol", "Paracetamol", "500.00", 100));

        MedicineResponse fetched = medicineService.getMedicineById(created.getId());

        assertEquals("Emzor Paracetamol", fetched.getBrandName());
        assertEquals("Paracetamol", fetched.getGenericName());
        assertEquals("500mg", fetched.getStrength());
        assertEquals("Tablet", fetched.getDosageForm());
        assertEquals("Emzor", fetched.getManufacturerName());
        assertEquals("EMP2026001", fetched.getBatchNumber());
        assertEquals(new BigDecimal("500.00"), fetched.getUnitPrice());
        assertEquals(100, fetched.getQuantityInStock());
    }

    @Test
    void testGetUnknownMedicineThrowsMedicineNotFoundException() {
        assertThrows(MedicineNotFoundException.class, () -> medicineService.getMedicineById(999L));
    }

    @Test
    void testSearchMedicinesMatchesPartialBrandAndGenericNames() {
        medicineService.createMedicine(buildCreateRequest("Emzor Paracetamol", "Paracetamol", "500.00", 100));
        medicineService.createMedicine(buildCreateRequest("Panadol Syrup", "Paracetamol", "1200.00", 30));
        medicineService.createMedicine(buildCreateRequest("Amoxil", "Amoxicillin", "1500.00", 50));

        List<MedicineResponse> results = medicineService.searchMedicines(new SearchMedicineRequest("Para"));

        assertEquals(2, results.size());
    }

    @Test
    void testCreateMedicineRejectsInvalidFields() {
        assertThrows(ValidationException.class,
                () -> medicineService.createMedicine(buildCreateRequest(" ", "Paracetamol", "500.00", 10)));
        assertThrows(ValidationException.class,
                () -> medicineService.createMedicine(buildCreateRequest("Emzor", "Paracetamol", "-10.00", 10)));
        assertThrows(ValidationException.class,
                () -> medicineService.createMedicine(buildCreateRequest("Emzor", "Paracetamol", "500.00", -1)));
    }

    @Test
    void testUpdateAndDeleteMedicinePersistsChanges() {
        MedicineResponse created = medicineService.createMedicine(
                buildCreateRequest("Emzor Paracetamol", "Paracetamol", "500.00", 100));

        UpdateMedicineRequest update = new UpdateMedicineRequest(
                created.getId(),
                "Panadol",
                "Paracetamol",
                "500mg",
                "Tablet",
                "GSK",
                "GSK2026009",
                LocalDate.of(2026, 2, 1),
                LocalDate.of(2028, 2, 1),
                new BigDecimal("650.00"),
                80
        );

        MedicineResponse updated = medicineService.updateMedicine(update);
        assertEquals("Panadol", updated.getBrandName());
        assertEquals(new BigDecimal("650.00"), medicineService.getMedicineById(created.getId()).getUnitPrice());

        medicineService.deleteMedicine(new DeleteMedicineRequest(created.getId()));
        assertEquals(0, medicineRepository.count());
    }
}
