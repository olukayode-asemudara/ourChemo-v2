package ng.ourChemo.controllers;

import ng.ourChemo.data.repositories.MedicineRepository;
import ng.ourChemo.data.repositories.SaleRepository;
import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.dtos.requests.CreateMedicineRequest;
import ng.ourChemo.dtos.requests.CreateSaleRequest;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.RegisterUserRequest;
import ng.ourChemo.dtos.requests.SaleItemRequest;
import ng.ourChemo.dtos.responses.LoginUserResponse;
import ng.ourChemo.dtos.responses.MedicineResponse;
import ng.ourChemo.dtos.responses.SaleResponse;
import ng.ourChemo.utils.DataInitializer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
public class PharmacyControllersIntegrationTest {

    @Autowired
    private AuthControllers authControllers;

    @Autowired
    private MedicineController medicineController;

    @Autowired
    private SaleController saleController;

    @Autowired
    private DataInitializer dataInitializer;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private MedicineRepository medicineRepository;

    @Autowired
    private SaleRepository saleRepository;

    @BeforeEach
    void setUp() {
        saleRepository.deleteAll();
        medicineRepository.deleteAll();
        userRepository.deleteAll();
    }

    @Test
    void testSpringContextWiresAllLayersAndDataInitializerSeedsSampleData() {
        dataInitializer.seedIfEmpty();

        assertTrue(userRepository.count() >= 2);
        assertTrue(medicineRepository.count() >= 5);
        assertEquals(medicineRepository.count(), medicineController.getAllMedicines().size());
    }

    @Test
    void testEndToEndFlowThroughControllersUsingDtos() {
        authControllers.registerChemist(new RegisterUserRequest("Olukayode", "kayus", "pass123"));
        LoginUserResponse login = authControllers.loginChemist(new LoginUserRequest("kayus", "pass123"));
        assertTrue(login.isLoggedIn());

        MedicineResponse med = medicineController.createMedicine(new CreateMedicineRequest(
                "Emzor Paracetamol",
                "Paracetamol",
                "500mg",
                "Tablet",
                "Emzor",
                "EMP2026001",
                LocalDate.of(2026, 1, 10),
                LocalDate.of(2028, 1, 10),
                new BigDecimal("500.00"),
                20
        ));

        assertEquals(1, medicineController.searchMedicines("para").size());

        SaleResponse sale = saleController.createSale(new CreateSaleRequest(
                "kayus",
                List.of(new SaleItemRequest(med.getId(), 3))
        ));

        assertEquals(new BigDecimal("1500.00"), sale.getTotalAmount());
        assertEquals(17, medicineController.getMedicineById(med.getId()).getQuantityInStock());
        assertEquals(1, saleController.getAllSales().size());
    }
}
