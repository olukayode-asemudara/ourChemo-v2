package ng.ourChemo.services;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.repositories.DrugRepository;
import ng.ourChemo.dtos.requests.CreateDrugRequest;
import ng.ourChemo.dtos.requests.DeleteDrugRequest;
import ng.ourChemo.dtos.requests.UpdateDrugRequest;
import ng.ourChemo.dtos.responses.CreateDrugResponse;
import ng.ourChemo.dtos.responses.DeleteDrugResponse;
import ng.ourChemo.dtos.responses.UpdateDrugResponse;
import ng.ourChemo.utils.DrugMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ChemistServiceImpl implements ChemistService {

    @Autowired
    private DrugRepository repository;

    @Override
    public CreateDrugResponse createDrug(CreateDrugRequest drugRequest) {

        if (drugRequest == null)
            throw new IllegalArgumentException("Cannot create a null drug");

        if (drugRequest.getName().equals(" ") || drugRequest.getName().contains(" "))
            throw new IllegalArgumentException("Drug name cannot have whitespaces or empty field");

        if (drugRequest.getBrand().equals(" ") || drugRequest.getBrand().contains(" "))
            throw new IllegalArgumentException("Drug brand cannot have whitespaces or empty field");

        if (drugRequest.getQuantity() <= 0)
            throw new IllegalArgumentException("Quantity must be greater than zero");

        if (repository.findByName(drugRequest.getName()) != null)
            throw new IllegalArgumentException("Drug already exists");

        Drug newDrug = DrugMapper.mapDrug(drugRequest);
        repository.save(newDrug);

        return DrugMapper.mapDrugResponse(newDrug);
    }

    @Override
    public DeleteDrugResponse deleteDrug(DeleteDrugRequest drugRequest) {

        if (drugRequest == null)
            throw new IllegalArgumentException("Request cannot be null");

        Drug drug = repository.findByName(drugRequest.getName());

        if (drug == null)
            throw new IllegalArgumentException("Drug does not exist");

        repository.delete(drug);

        return new DeleteDrugResponse();
    }

    @Override
    public void deleteDrugs() {
        repository.deleteAll();
    }

    @Override
    public UpdateDrugResponse updateDrug(UpdateDrugRequest drugRequest) {

        if (drugRequest == null)
            throw new IllegalArgumentException("Cannot update a null drug");

        Drug drug = repository.findByName(drugRequest.getName());

        if (drug == null)
            throw new IllegalArgumentException("Drug does not exist");

        drug.setName(drugRequest.getNewName());
        drug.setBrand(drugRequest.getNewBrand());
        drug.setQuantity(drugRequest.getNewQuantity());

        UpdateDrugResponse response = new UpdateDrugResponse();
        response.setNewName(drug.getName());
        response.setNewBrand(drug.getBrand());
        response.setQuantity(drug.getQuantity());

        return response;
    }
}