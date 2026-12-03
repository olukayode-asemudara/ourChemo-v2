package ng.ourChemo.services;

import ng.ourChemo.data.models.Medicine;
import ng.ourChemo.data.models.Sale;
import ng.ourChemo.data.models.SaleItem;
import ng.ourChemo.data.models.User;
import ng.ourChemo.data.repositories.MedicineRepository;
import ng.ourChemo.data.repositories.SaleRepository;
import ng.ourChemo.data.repositories.UserRepository;
import ng.ourChemo.dtos.requests.CreateSaleRequest;
import ng.ourChemo.dtos.requests.SaleItemRequest;
import ng.ourChemo.dtos.responses.SaleResponse;
import ng.ourChemo.exceptions.AuthenticationException;
import ng.ourChemo.exceptions.InsufficientStockException;
import ng.ourChemo.exceptions.MedicineNotFoundException;
import ng.ourChemo.exceptions.ValidationException;
import ng.ourChemo.utils.SaleMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SaleServiceImpl implements SaleService {

    private final MedicineRepository medicineRepository;
    private final UserRepository userRepository;
    private final SaleRepository saleRepository;

    public SaleServiceImpl(
            MedicineRepository medicineRepository,
            UserRepository userRepository,
            SaleRepository saleRepository
    ) {
        this.medicineRepository = medicineRepository;
        this.userRepository = userRepository;
        this.saleRepository = saleRepository;
    }

    @Override
    public SaleResponse createSale(CreateSaleRequest request) {
        if (request == null) {
            throw new ValidationException("Sale request cannot be null");
        }
        if (request.getUsername() == null || request.getUsername().trim().isEmpty()) {
            throw new ValidationException("Staff username is required");
        }
        User staff = userRepository.findByUsername(request.getUsername().trim())
                .orElseThrow(() -> new AuthenticationException("Staff user not found"));

        if (request.getItems() == null || request.getItems().isEmpty()) {
            throw new ValidationException("Sale must contain at least one medicine");
        }

        // Validate all requested items and aggregate stock requirements before mutating any inventory.
        Map<Long, Medicine> resolvedMedicines = new HashMap<>();
        Map<Long, Integer> totalRequestedByMedicine = new HashMap<>();
        for (SaleItemRequest itemRequest : request.getItems()) {
            if (itemRequest == null || itemRequest.getQuantity() <= 0) {
                throw new ValidationException("Sale quantity must be greater than zero");
            }
            Medicine medicine = resolvedMedicines.computeIfAbsent(
                    itemRequest.getMedicineId(),
                    id -> medicineRepository.findById(id)
                            .orElseThrow(() -> new MedicineNotFoundException("Medicine not found with ID: " + id))
            );
            totalRequestedByMedicine.merge(medicine.getId(), itemRequest.getQuantity(), Integer::sum);
        }

        for (Map.Entry<Long, Integer> entry : totalRequestedByMedicine.entrySet()) {
            Medicine medicine = resolvedMedicines.get(entry.getKey());
            int requested = entry.getValue();
            if (requested > medicine.getQuantityInStock()) {
                throw new InsufficientStockException(
                        "Insufficient stock for " + medicine.getBrandName()
                                + ". Available: " + medicine.getQuantityInStock()
                                + ", Requested: " + requested
                );
            }
        }

        List<SaleItem> saleItems = new ArrayList<>();
        BigDecimal saleTotal = BigDecimal.ZERO;

        for (SaleItemRequest itemRequest : request.getItems()) {
            Medicine medicine = resolvedMedicines.get(itemRequest.getMedicineId());
            medicine.setQuantityInStock(medicine.getQuantityInStock() - itemRequest.getQuantity());
            medicineRepository.save(medicine);

            BigDecimal unitPriceAtSale = medicine.getUnitPrice();
            BigDecimal lineTotal = unitPriceAtSale.multiply(BigDecimal.valueOf(itemRequest.getQuantity()));
            saleTotal = saleTotal.add(lineTotal);

            saleItems.add(new SaleItem(
                    medicine.getId(),
                    medicine.getBrandName(),
                    medicine.getGenericName(),
                    medicine.getStrength(),
                    medicine.getDosageForm(),
                    itemRequest.getQuantity(),
                    unitPriceAtSale,
                    lineTotal
            ));
        }

        Sale sale = new Sale(
                0,
                LocalDateTime.now(),
                staff.getUsername(),
                staff.getName(),
                saleItems,
                saleTotal
        );

        Sale savedSale = saleRepository.save(sale);
        return SaleMapper.mapSaleResponse(savedSale);
    }

    @Override
    public List<SaleResponse> getAllSales() {
        return saleRepository.findAll().stream()
                .map(SaleMapper::mapSaleResponse)
                .toList();
    }

    @Override
    public SaleResponse getSaleById(long saleId) {
        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new ValidationException("Sale not found with ID: " + saleId));
        return SaleMapper.mapSaleResponse(sale);
    }
}
