package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.CreateDrugRequest;
import ng.ourChemo.dtos.responses.CreateDrugResponses;

public interface DrugServices {
    CreateDrugResponses createDrug(CreateDrugRequest drugRequest);
}
