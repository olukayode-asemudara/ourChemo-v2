package ng.ourChemo.services;

import ng.ourChemo.data.models.Medicine;
import ng.ourChemo.data.repositories.MedicineRepository;
import ng.ourChemo.dtos.requests.CreateMedicineRequest;
import ng.ourChemo.dtos.requests.DeleteMedicineRequest;
import ng.ourChemo.dtos.requests.SearchMedicineRequest;
import ng.ourChemo.dtos.requests.UpdateMedicineRequest;
import ng.ourChemo.dtos.responses.DeleteMedicineResponse;
import ng.ourChemo.dtos.responses.MedicineResponse;
import ng.ourChemo.exceptions.MedicineNotFoundException;
import ng.ourChemo.exceptions.ValidationException;
import ng.ourChemo.utils.MedicineMapper;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class MedicineServiceImpl implements MedicineService {

    private final MedicineRepository medicineRepository;

    public MedicineServiceImpl(MedicineRepository medicineRepository) {
        this.medicineRepository = medicineRepository;
    }

    @Override
    public MedicineResponse createMedicine(CreateMedicineRequest request) {
        if (request == null) {
            throw new ValidationException("Medicine request cannot be null");
        }
        validateMedicineFields(
                request.getBrandName(),
                request.getGenericName(),
                request.getStrength(),
                request.getDosageForm(),
                request.getManufacturerName(),
                request.getBatchNumber(),
                request.getUnitPrice(),
                request.getQuantityInStock()
        );

        Medicine saved = medicineRepository.save(MedicineMapper.mapMedicine(request));
        return MedicineMapper.mapMedicineResponse(saved);
    }

    @Override
    public MedicineResponse getMedicineById(long id) {
        Medicine medicine = findMedicineOrThrow(id);
        return MedicineMapper.mapMedicineResponse(medicine);
    }

    @Override
    public List<MedicineResponse> getAllMedicines() {
        return medicineRepository.findAll().stream()
                .map(MedicineMapper::mapMedicineResponse)
                .toList();
    }

    @Override
    public List<MedicineResponse> searchMedicines(SearchMedicineRequest request) {
        String query = request == null ? "" : request.getQuery();
        return medicineRepository.searchByBrandOrGenericName(query).stream()
                .map(MedicineMapper::mapMedicineResponse)
                .toList();
    }

    @Override
    public MedicineResponse updateMedicine(UpdateMedicineRequest request) {
        if (request == null) {
            throw new ValidationException("Update medicine request cannot be null");
        }
        Medicine medicine = findMedicineOrThrow(request.getId());
        validateMedicineFields(
                request.getBrandName(),
                request.getGenericName(),
                request.getStrength(),
                request.getDosageForm(),
                request.getManufacturerName(),
                request.getBatchNumber(),
                request.getUnitPrice(),
                request.getQuantityInStock()
        );

        MedicineMapper.mapMedicineUpdate(medicine, request);
        Medicine updated = medicineRepository.save(medicine);
        return MedicineMapper.mapMedicineResponse(updated);
    }

    @Override
    public DeleteMedicineResponse deleteMedicine(DeleteMedicineRequest request) {
        if (request == null) {
            throw new ValidationException("Delete medicine request cannot be null");
        }
        Medicine medicine = findMedicineOrThrow(request.getId());
        medicineRepository.delete(medicine);
        return new DeleteMedicineResponse(medicine.getId(), medicine.getBrandName(), "Medicine deleted successfully");
    }

    @Override
    public void deleteAllMedicines() {
        medicineRepository.deleteAll();
    }

    private Medicine findMedicineOrThrow(long id) {
        return medicineRepository.findById(id)
                .orElseThrow(() -> new MedicineNotFoundException("Medicine not found with ID: " + id));
    }

    private void validateMedicineFields(
            String brandName,
            String genericName,
            String strength,
            String dosageForm,
            String manufacturerName,
            String batchNumber,
            BigDecimal unitPrice,
            int quantityInStock
    ) {
        requireNonBlank(brandName, "Brand name cannot be empty");
        requireNonBlank(genericName, "Generic name cannot be empty");
        requireNonBlank(strength, "Strength cannot be empty");
        requireNonBlank(dosageForm, "Dosage form cannot be empty");
        requireNonBlank(manufacturerName, "Manufacturer name cannot be empty");
        requireNonBlank(batchNumber, "Batch number cannot be empty");
        if (unitPrice == null || unitPrice.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationException("Unit price must be greater than zero");
        }
        if (quantityInStock < 0) {
            throw new ValidationException("Quantity in stock cannot be negative");
        }
    }

    private void requireNonBlank(String value, String message) {
        if (value == null || value.trim().isEmpty()) {
            throw new ValidationException(message);
        }
    }
}
