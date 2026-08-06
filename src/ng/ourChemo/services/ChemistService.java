package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.CreateDrugRequest;
import ng.ourChemo.dtos.requests.DeleteDrugRequest;
import ng.ourChemo.dtos.requests.UpdateDrugRequest;
import ng.ourChemo.dtos.responses.CreateDrugResponse;
import ng.ourChemo.dtos.responses.DeleteDrugResponse;
import ng.ourChemo.dtos.responses.UpdateDrugResponse;

public interface ChemistService {

    CreateDrugResponse createDrug(CreateDrugRequest drugRequest);

    DeleteDrugResponse deleteDrug(DeleteDrugRequest drugRequest);

    void deleteDrugs();

    UpdateDrugResponse updateDrug(UpdateDrugRequest drugRequest);
}