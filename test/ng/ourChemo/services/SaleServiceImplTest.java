package ng.ourChemo.services;

import ng.ourChemo.data.models.Manufacturer;
import ng.ourChemo.data.models.Medicine;
import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.InMemoryMedicineRepository;
import ng.ourChemo.data.repositories.InMemorySaleRepository;
import ng.ourChemo.data.repositories.InMemoryUserRepository;
import ng.ourChemo.data.repositories.MedicineRepository;
import ng.ourChemo.data.repositories.SaleRepository;
import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.dtos.requests.CreateSaleRequest;
import ng.ourChemo.dtos.requests.SaleItemRequest;
import ng.ourChemo.dtos.responses.SaleResponse;
import ng.ourChemo.exceptions.InsufficientStockException;
import ng.ourChemo.exceptions.MedicineNotFoundException;
import ng.ourChemo.exceptions.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class SaleServiceImplTest {

    private MedicineRepository medicineRepository;
    private UserRepository userRepository;
    private SaleRepository saleRepository;
    private SaleService saleService;

    private Medicine paracetamol;
    private Medicine vitaminC;
    private Medicine amoxicillin;

    @BeforeEach
    void setUp() {
        medicineRepository = new InMemoryMedicineRepository();
        userRepository = new InMemoryUserRepository();
        saleRepository = new InMemorySaleRepository();
        saleService = new SaleServiceImpl(medicineRepository, userRepository, saleRepository);

        userRepository.save(new User(0, "Olukayode", "kayus", "password", true));

        paracetamol = medicineRepository.save(new Medicine(
                0, "Emzor Paracetamol", "Paracetamol", "500mg", "Tablet",
                new Manufacturer("Emzor"), "EMP001",
                LocalDate.of(2026, 1, 10), LocalDate.of(2028, 1, 10),
                new BigDecimal("500.00"), 10
        ));
        vitaminC = medicineRepository.save(new Medicine(
                0, "Emzor Vitamin C", "Ascorbic Acid", "1000mg", "Tablet",
                new Manufacturer("Emzor"), "EVC002",
                LocalDate.of(2026, 1, 15), LocalDate.of(2028, 1, 15),
                new BigDecimal("1000.00"), 15
        ));
        amoxicillin = medicineRepository.save(new Medicine(
                0, "Amoxil", "Amoxicillin", "500mg", "Capsule",
                new Manufacturer("GSK"), "AMX003",
                LocalDate.of(2026, 2, 1), LocalDate.of(2028, 2, 1),
                new BigDecimal("3000.00"), 5
        ));
    }

    @Test
    void testCreateMultiItemSaleCalculatesTotalsReducesStockAndRecordsSale() {
        CreateSaleRequest request = new CreateSaleRequest("kayus", List.of(
                new SaleItemRequest(paracetamol.getId(), 2),
                new SaleItemRequest(vitaminC.getId(), 2),
                new SaleItemRequest(amoxicillin.getId(), 1)
        ));

        SaleResponse response = saleService.createSale(request);

        assertEquals(1, response.getSaleId());
        assertEquals("kayus", response.getProcessedByUsername());
        assertEquals(3, response.getItems().size());
        assertEquals(new BigDecimal("6000.00"), response.getTotalAmount());
        assertEquals(8, medicineRepository.findById(paracetamol.getId()).orElseThrow().getQuantityInStock());
        assertEquals(13, medicineRepository.findById(vitaminC.getId()).orElseThrow().getQuantityInStock());
        assertEquals(4, medicineRepository.findById(amoxicillin.getId()).orElseThrow().getQuantityInStock());
        assertEquals(1, saleService.getAllSales().size());
    }

    @Test
    void testInsufficientStockRejectsSaleAndDoesNotReduceAnyStock() {
        CreateSaleRequest request = new CreateSaleRequest("kayus", List.of(
                new SaleItemRequest(paracetamol.getId(), 2),
                new SaleItemRequest(amoxicillin.getId(), 10)
        ));

        InsufficientStockException exception = assertThrows(InsufficientStockException.class,
                () -> saleService.createSale(request));

        assertTrue(exception.getMessage().contains("Available: 5"));
        assertTrue(exception.getMessage().contains("Requested: 10"));
        assertEquals(10, medicineRepository.findById(paracetamol.getId()).orElseThrow().getQuantityInStock());
        assertEquals(5, medicineRepository.findById(amoxicillin.getId()).orElseThrow().getQuantityInStock());
        assertEquals(0, saleRepository.count());
    }

    @Test
    void testDuplicateLineItemsInSameSaleValidateCombinedStock() {
        CreateSaleRequest request = new CreateSaleRequest("kayus", List.of(
                new SaleItemRequest(amoxicillin.getId(), 3),
                new SaleItemRequest(amoxicillin.getId(), 3)
        ));

        assertThrows(InsufficientStockException.class, () -> saleService.createSale(request));
        assertEquals(5, medicineRepository.findById(amoxicillin.getId()).orElseThrow().getQuantityInStock());
    }

    @Test
    void testCompletedSalePreservesPriceWhenMedicinePriceChangesLater() {
        SaleResponse sale = saleService.createSale(new CreateSaleRequest("kayus", List.of(
                new SaleItemRequest(paracetamol.getId(), 2)
        )));

        Medicine stored = medicineRepository.findById(paracetamol.getId()).orElseThrow();
        stored.setUnitPrice(new BigDecimal("900.00"));
        medicineRepository.save(stored);

        SaleResponse previousSale = saleService.getSaleById(sale.getSaleId());
        assertEquals(new BigDecimal("500.00"), previousSale.getItems().get(0).getUnitPriceAtSale());
        assertEquals(new BigDecimal("1000.00"), previousSale.getTotalAmount());
    }

    @Test
    void testCreateSaleValidatesEmptyItemsAndUnknownMedicine() {
        assertThrows(ValidationException.class,
                () -> saleService.createSale(new CreateSaleRequest("kayus", List.of())));
        assertThrows(ValidationException.class,
                () -> saleService.createSale(new CreateSaleRequest("kayus", List.of(new SaleItemRequest(paracetamol.getId(), 0)))));
        assertThrows(MedicineNotFoundException.class,
                () -> saleService.createSale(new CreateSaleRequest("kayus", List.of(new SaleItemRequest(999L, 1)))));
    }
}
