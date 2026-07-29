package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.CreateDrugRequest;
import ng.ourChemo.dtos.requests.DeleteDrugRequest;
import ng.ourChemo.dtos.requests.UpdateDrugRequest;
import ng.ourChemo.dtos.responses.CreateDrugResponses;
import ng.ourChemo.dtos.responses.DeleteDrugResponse;
import ng.ourChemo.dtos.responses.UpdateDrugResponse;

public interface DrugServices {

    CreateDrugResponses createDrug(CreateDrugRequest drugRequest);

    DeleteDrugResponse deleteDrug(DeleteDrugRequest drugRequest);

    void deleteDrugs();

    UpdateDrugResponse updateDrug(UpdateDrugRequest drugRequest);
}