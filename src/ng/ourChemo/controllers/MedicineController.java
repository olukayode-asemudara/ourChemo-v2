package ng.ourChemo.controllers;

import ng.ourChemo.dtos.requests.CreateMedicineRequest;
import ng.ourChemo.dtos.requests.DeleteMedicineRequest;
import ng.ourChemo.dtos.requests.SearchMedicineRequest;
import ng.ourChemo.dtos.requests.UpdateMedicineRequest;
import ng.ourChemo.dtos.responses.DeleteMedicineResponse;
import ng.ourChemo.dtos.responses.MedicineResponse;
import ng.ourChemo.services.MedicineService;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/medicines")
public class MedicineController {

    private final MedicineService medicineService;

    public MedicineController(MedicineService medicineService) {
        this.medicineService = medicineService;
    }

    @PostMapping
    public MedicineResponse createMedicine(@RequestBody CreateMedicineRequest request) {
        return medicineService.createMedicine(request);
    }

    @GetMapping
    public List<MedicineResponse> getAllMedicines() {
        return medicineService.getAllMedicines();
    }

    @GetMapping("/{id}")
    public MedicineResponse getMedicineById(@PathVariable("id") long id) {
        return medicineService.getMedicineById(id);
    }

    @GetMapping("/search")
    public List<MedicineResponse> searchMedicines(@RequestParam(value = "query", defaultValue = "") String query) {
        return medicineService.searchMedicines(new SearchMedicineRequest(query));
    }

    public List<MedicineResponse> searchMedicines(SearchMedicineRequest request) {
        return medicineService.searchMedicines(request);
    }

    @PutMapping
    public MedicineResponse updateMedicine(@RequestBody UpdateMedicineRequest request) {
        return medicineService.updateMedicine(request);
    }

    @DeleteMapping
    public DeleteMedicineResponse deleteMedicine(@RequestBody DeleteMedicineRequest request) {
        return medicineService.deleteMedicine(request);
    }
}
