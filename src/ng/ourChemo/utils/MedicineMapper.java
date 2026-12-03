package ng.ourChemo.utils;

import ng.ourChemo.data.models.Manufacturer;
import ng.ourChemo.data.models.Medicine;
import ng.ourChemo.dtos.requests.CreateMedicineRequest;
import ng.ourChemo.dtos.requests.UpdateMedicineRequest;
import ng.ourChemo.dtos.responses.MedicineResponse;

import java.math.BigDecimal;
import java.time.LocalDate;

public class MedicineMapper {

    public static Medicine mapMedicine(CreateMedicineRequest request) {
        Medicine medicine = new Medicine();
        applyFields(
                medicine,
                request.getBrandName(),
                request.getGenericName(),
                request.getStrength(),
                request.getDosageForm(),
                request.getManufacturerName(),
                request.getBatchNumber(),
                request.getManufactureDate(),
                request.getExpiryDate(),
                request.getUnitPrice(),
                request.getQuantityInStock()
        );
        return medicine;
    }

    public static void mapMedicineUpdate(Medicine medicine, UpdateMedicineRequest request) {
        applyFields(
                medicine,
                request.getBrandName(),
                request.getGenericName(),
                request.getStrength(),
                request.getDosageForm(),
                request.getManufacturerName(),
                request.getBatchNumber(),
                request.getManufactureDate(),
                request.getExpiryDate(),
                request.getUnitPrice(),
                request.getQuantityInStock()
        );
    }

    private static void applyFields(
            Medicine medicine,
            String brandName,
            String genericName,
            String strength,
            String dosageForm,
            String manufacturerName,
            String batchNumber,
            LocalDate manufactureDate,
            LocalDate expiryDate,
            BigDecimal unitPrice,
            int quantityInStock
    ) {
        medicine.setBrandName(brandName.trim());
        medicine.setGenericName(genericName.trim());
        medicine.setStrength(strength.trim());
        medicine.setDosageForm(dosageForm.trim());
        medicine.setManufacturer(new Manufacturer(manufacturerName.trim()));
        medicine.setBatchNumber(batchNumber.trim());
        medicine.setManufactureDate(manufactureDate);
        medicine.setExpiryDate(expiryDate);
        medicine.setUnitPrice(unitPrice);
        medicine.setQuantityInStock(quantityInStock);
    }

    public static MedicineResponse mapMedicineResponse(Medicine medicine) {
        String manufacturerName = medicine.getManufacturer() != null
                ? medicine.getManufacturer().getName()
                : "";
        return new MedicineResponse(
                medicine.getId(),
                medicine.getBrandName(),
                medicine.getGenericName(),
                medicine.getStrength(),
                medicine.getDosageForm(),
                manufacturerName,
                medicine.getBatchNumber(),
                medicine.getManufactureDate(),
                medicine.getExpiryDate(),
                medicine.getUnitPrice(),
                medicine.getQuantityInStock()
        );
    }
}
