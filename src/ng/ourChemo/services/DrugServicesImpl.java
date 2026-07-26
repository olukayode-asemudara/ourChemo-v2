package ng.ourChemo.services;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.repositories.DrugRepository;
import ng.ourChemo.data.repositories.DrugRepositoryImpl;
import ng.ourChemo.dtos.requests.CreateDrugRequest;
import ng.ourChemo.dtos.responses.CreateDrugResponses;

public class DrugServicesImpl implements DrugServices{

    DrugRepository repository = new DrugRepositoryImpl();

    @Override
    public CreateDrugResponses createDrug(CreateDrugRequest drugRequest){
        Drug newDrug = new Drug();
        newDrug.setName(drugRequest.getName());
        newDrug.setBrand(drugRequest.getBrand());
        newDrug.setQuantity(drugRequest.getQuantity());

        repository.saveDrug(newDrug);

        return null;
    }
}
