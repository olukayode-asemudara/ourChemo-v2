package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Sale;
import ng.ourChemo.data.models.SaleItem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class InMemorySaleRepositoryTest {

    private SaleRepository saleRepository;

    @BeforeEach
    void setUp() {
        saleRepository = new InMemorySaleRepository();
    }

    @Test
    void testSaveAndFindSaleById() {
        SaleItem item = new SaleItem(
                101L,
                "Emzor Paracetamol",
                "Paracetamol",
                "500mg",
                "Tablet",
                2,
                new BigDecimal("500.00"),
                new BigDecimal("1000.00")
        );
        Sale sale = new Sale(
                0,
                LocalDateTime.now(),
                "kayus",
                "Olukayode",
                List.of(item),
                new BigDecimal("1000.00")
        );

        Sale saved = saleRepository.save(sale);

        assertEquals(1, saved.getId());
        assertEquals(1, saleRepository.count());
        assertTrue(saleRepository.findById(1).isPresent());
        assertEquals(1, saleRepository.findAll().size());
    }

    @Test
    void testSaveMultipleSalesGeneratesUniqueIds() {
        Sale first = saleRepository.save(new Sale(0, LocalDateTime.now(), "kayus", "Olukayode", List.of(), BigDecimal.ZERO));
        Sale second = saleRepository.save(new Sale(0, LocalDateTime.now(), "ada", "Adaobi", List.of(), BigDecimal.ZERO));

        assertEquals(1, first.getId());
        assertEquals(2, second.getId());
        assertEquals(2, saleRepository.count());
    }
}
