package ng.ourChemo.presentation;

import ng.ourChemo.controllers.AuthControllers;
import ng.ourChemo.controllers.MedicineController;
import ng.ourChemo.controllers.SaleController;
import ng.ourChemo.dtos.requests.CreateSaleRequest;
import ng.ourChemo.dtos.requests.LoginUserRequest;
import ng.ourChemo.dtos.requests.LogoutUserRequest;
import ng.ourChemo.dtos.requests.SaleItemRequest;
import ng.ourChemo.dtos.requests.SearchMedicineRequest;
import ng.ourChemo.dtos.responses.LoginUserResponse;
import ng.ourChemo.dtos.responses.MedicineResponse;
import ng.ourChemo.dtos.responses.SaleItemResponse;
import ng.ourChemo.dtos.responses.SaleResponse;
import ng.ourChemo.exceptions.AuthenticationException;
import ng.ourChemo.exceptions.InsufficientStockException;
import ng.ourChemo.exceptions.MedicineNotFoundException;
import ng.ourChemo.exceptions.ValidationException;
import org.springframework.stereotype.Component;

import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

@Component
public class PharmacyConsoleUI {

    private static final DateTimeFormatter DATE_TIME_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final AuthControllers authControllers;
    private final MedicineController medicineController;
    private final SaleController saleController;

    public PharmacyConsoleUI(
            AuthControllers authControllers,
            MedicineController medicineController,
            SaleController saleController
    ) {
        this.authControllers = authControllers;
        this.medicineController = medicineController;
        this.saleController = saleController;
    }

    public void start() {
        start(new Scanner(System.in));
    }

    public void start(Scanner scanner) {
        System.out.println("=== OurChemo Pharmacy Management System (Phase 1) ===");

        LoginUserResponse loggedInUser = promptLogin(scanner);
        if (loggedInUser == null) {
            System.out.println("Goodbye.");
            return;
        }

        boolean running = true;
        while (running) {
            printMainMenu(loggedInUser);
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> handleSearchMedicine(scanner);
                case "2" -> handleViewMedicineDetails(scanner);
                case "3" -> handleSellMedicine(scanner, loggedInUser.getUsername());
                case "4" -> handleViewSales();
                case "5" -> {
                    authControllers.logoutChemist(new LogoutUserRequest(loggedInUser.getUsername()));
                    System.out.println("Logged out. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid selection. Please choose 1-5.");
            }
        }
    }

    private LoginUserResponse promptLogin(Scanner scanner) {
        while (true) {
            System.out.println("\n--- Staff Login (type 'exit' as username to quit) ---");
            System.out.print("Username: ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            String username = scanner.nextLine().trim();
            if ("exit".equalsIgnoreCase(username)) {
                return null;
            }
            System.out.print("Password: ");
            if (!scanner.hasNextLine()) {
                return null;
            }
            String password = scanner.nextLine();

            try {
                LoginUserResponse response = authControllers.loginChemist(new LoginUserRequest(username, password));
                System.out.println("Welcome, " + response.getName() + "!");
                return response;
            } catch (AuthenticationException | ValidationException ex) {
                System.out.println(ex.getMessage());
            }
        }
    }

    private void printMainMenu(LoginUserResponse user) {
        System.out.println("\n--- Main Menu (Staff: " + user.getUsername() + ") ---");
        System.out.println("1. Search Medicine");
        System.out.println("2. View Medicine Details");
        System.out.println("3. Sell Medicine");
        System.out.println("4. View Previous Sales");
        System.out.println("5. Logout");
        System.out.print("Select option: ");
    }

    private void handleSearchMedicine(Scanner scanner) {
        System.out.print("Enter brand or generic name (leave blank for all): ");
        String query = scanner.nextLine();
        List<MedicineResponse> results = medicineController.searchMedicines(new SearchMedicineRequest(query));
        if (results.isEmpty()) {
            System.out.println("No matching medicines found.");
            return;
        }
        System.out.println("\nMatching Medicines:");
        for (MedicineResponse med : results) {
            System.out.printf("ID: %d | %s (%s) %s %s | Price: ₦%.2f | Stock: %d%n",
                    med.getId(), med.getBrandName(), med.getGenericName(),
                    med.getStrength(), med.getDosageForm(),
                    med.getUnitPrice(), med.getQuantityInStock());
        }
    }

    private void handleViewMedicineDetails(Scanner scanner) {
        System.out.print("Enter Medicine ID: ");
        String input = scanner.nextLine().trim();
        try {
            long id = Long.parseLong(input);
            MedicineResponse med = medicineController.getMedicineById(id);
            System.out.println("\n--- Medicine Details ---");
            System.out.println("Medicine ID: " + med.getId());
            System.out.println("Brand Name: " + med.getBrandName());
            System.out.println("Generic Name: " + med.getGenericName());
            System.out.println("Strength: " + med.getStrength());
            System.out.println("Dosage Form: " + med.getDosageForm());
            System.out.println("Manufacturer: " + med.getManufacturerName());
            System.out.println("Batch Number: " + med.getBatchNumber());
            System.out.println("Manufacture Date: " + med.getManufactureDate());
            System.out.println("Expiry Date: " + med.getExpiryDate());
            System.out.printf("Unit Price: ₦%.2f%n", med.getUnitPrice());
            System.out.println("Quantity in Stock: " + med.getQuantityInStock());
        } catch (NumberFormatException ex) {
            System.out.println("Invalid Medicine ID.");
        } catch (MedicineNotFoundException ex) {
            System.out.println(ex.getMessage());
        }
    }

    private void handleSellMedicine(Scanner scanner, String username) {
        List<SaleItemRequest> cart = new ArrayList<>();
        boolean adding = true;
        while (adding) {
            handleSearchMedicine(scanner);
            System.out.print("Enter Medicine ID to add: ");
            long medicineId;
            try {
                medicineId = Long.parseLong(scanner.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid Medicine ID.");
                continue;
            }

            System.out.print("Enter quantity: ");
            int quantity;
            try {
                quantity = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException ex) {
                System.out.println("Invalid quantity.");
                continue;
            }

            cart.add(new SaleItemRequest(medicineId, quantity));
            System.out.print("Add more medicines? (y/n): ");
            String more = scanner.nextLine().trim();
            adding = "y".equalsIgnoreCase(more) || "yes".equalsIgnoreCase(more);
        }

        try {
            SaleResponse sale = saleController.createSale(new CreateSaleRequest(username, cart));
            System.out.println("\n--- Sale Completed ---");
            printSaleSummary(sale);
        } catch (InsufficientStockException | MedicineNotFoundException | ValidationException | AuthenticationException ex) {
            System.out.println("Sale rejected: " + ex.getMessage());
        }
    }

    private void handleViewSales() {
        List<SaleResponse> sales = saleController.getAllSales();
        if (sales.isEmpty()) {
            System.out.println("No sales recorded yet.");
            return;
        }
        System.out.println("\n--- Previous Sales ---");
        for (SaleResponse sale : sales) {
            printSaleSummary(sale);
            System.out.println("----------------------");
        }
    }

    private void printSaleSummary(SaleResponse sale) {
        System.out.println("Sale ID: " + sale.getSaleId());
        System.out.println("Date/Time: " + sale.getSaleDateTime().format(DATE_TIME_FORMATTER));
        System.out.println("Processed By: " + sale.getProcessedByName() + " (" + sale.getProcessedByUsername() + ")");
        for (SaleItemResponse item : sale.getItems()) {
            System.out.printf("  - %d x %s %s (%s) @ ₦%.2f = ₦%.2f%n",
                    item.getQuantity(), item.getBrandName(), item.getStrength(),
                    item.getDosageForm(), item.getUnitPriceAtSale(), item.getLineTotal());
        }
        System.out.printf("Total Amount: ₦%.2f%n", sale.getTotalAmount());
    }
}
