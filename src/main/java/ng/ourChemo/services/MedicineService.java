package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.CreateMedicineRequest;
import ng.ourChemo.dtos.requests.DeleteMedicineRequest;
import ng.ourChemo.dtos.requests.SearchMedicineRequest;
import ng.ourChemo.dtos.requests.UpdateMedicineRequest;
import ng.ourChemo.dtos.responses.DeleteMedicineResponse;
import ng.ourChemo.dtos.responses.MedicineResponse;

import java.util.List;

public interface MedicineService {
    MedicineResponse createMedicine(CreateMedicineRequest request);

    MedicineResponse getMedicineById(long id);

    List<MedicineResponse> getAllMedicines();

    List<MedicineResponse> searchMedicines(SearchMedicineRequest request);

    MedicineResponse updateMedicine(UpdateMedicineRequest request);

    DeleteMedicineResponse deleteMedicine(DeleteMedicineRequest request);

    void deleteAllMedicines();
}
