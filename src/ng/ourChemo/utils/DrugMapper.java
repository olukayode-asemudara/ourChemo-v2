package ng.ourChemo.utils;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.dtos.requests.CreateDrugRequest;
import ng.ourChemo.dtos.responses.CreateDrugResponse;

public class DrugMapper {
    public static Drug mapDrug(CreateDrugRequest drugRequest){
        Drug drug = new Drug();
        drug.setName(drugRequest.getName());
        drug.setQuantity(drugRequest.getQuantity());
        drug.setBrand(drugRequest.getBrand());
        drug.setExpiryDate(drugRequest.getExpiryDate());

        return drug;
    }

    public static CreateDrugResponse mapDrugResponse(Drug drug){
        CreateDrugResponse response = new CreateDrugResponse();
        response.setName(drug.getName());
        response.setBrand(drug.getBrand());
        response.setQuantity(drug.getQuantity());
        response.setExpiryDate(drug.getExpiryDate());

        return response;
    }
}
