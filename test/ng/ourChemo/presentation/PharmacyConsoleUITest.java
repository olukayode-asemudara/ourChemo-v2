package ng.ourChemo.presentation;

import ng.ourChemo.data.repositories.MedicineRepository;
import ng.ourChemo.data.repositories.SaleRepository;
import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.utils.DataInitializer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.NONE)
public class PharmacyConsoleUITest {

    @Autowired
    private PharmacyConsoleUI consoleUI;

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
        dataInitializer.seedIfEmpty();
    }

    @Test
    void testConsoleUserFlowLoginSearchViewSellViewSalesAndLogout() {
        String simulatedInput = String.join("\n",
                "kayus",          // login username
                "wrongpass",      // invalid password first
                "kayus",          // retry username
                "password123",    // valid password
                "1",              // search medicine
                "Para",           // query
                "2",              // view medicine details
                "1",              // medicine ID 1
                "3",              // sell medicine
                "Para",           // search inside sell flow
                "1",              // medicine ID 1
                "2",              // quantity 2
                "n",              // no more medicines
                "4",              // view sales
                "5"               // logout
        ) + "\n";

        PrintStream originalOut = System.out;
        ByteArrayOutputStream captured = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(captured));
            consoleUI.start(new Scanner(simulatedInput));
        } finally {
            System.setOut(originalOut);
        }

        String output = captured.toString();
        assertTrue(output.contains("Invalid username or password."));
        assertTrue(output.contains("Welcome, Olukayode Asemudara!"));
        assertTrue(output.contains("Emzor Paracetamol"));
        assertTrue(output.contains("Sale Completed"));
        assertTrue(output.contains("Total Amount: ₦1000.00"));
        assertTrue(output.contains("Logged out. Goodbye!"));
        assertEquals(98, medicineRepository.findById(1L).orElseThrow().getQuantityInStock());
        assertEquals(1, saleRepository.count());
    }
}
