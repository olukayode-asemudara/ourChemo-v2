package ng.ourChemo.services;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.repositories.DrugRepository;
import ng.ourChemo.data.repositories.DrugRepositoryImpl;
import ng.ourChemo.dtos.requests.CreateDrugRequest;
import ng.ourChemo.dtos.requests.DeleteDrugRequest;
import ng.ourChemo.dtos.requests.UpdateDrugRequest;
import ng.ourChemo.dtos.responses.CreateDrugResponses;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.YearMonth;

import static org.junit.jupiter.api.Assertions.*;

public class DrugServiceImplTest {

    private DrugRepository drugRepository;
    private CreateDrugRequest drugRequest;
    private DrugServices drugServices;

    @BeforeEach
    public void setUp() {
        drugRepository = new DrugRepositoryImpl();
        drugRequest = new CreateDrugRequest();
        drugServices = new DrugServicesImpl();
        drugRepository.deleteAll();
    }

    @Test
    public void testThatICanCreateDrug() {
        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);

        CreateDrugResponses response = drugServices.createDrug(drugRequest);

        assertEquals(1, drugRepository.drugCount());
    }

    @Test
    public void testDrugExpiryDateIsSaved() {
        CreateDrugRequest request = new CreateDrugRequest();
        request.setName("Paracetamol");
        request.setBrand("Emzor");
        request.setQuantity(100);
        request.setExpiryDate(YearMonth.of(2028, 12));

        drugServices.createDrug(request);

        Drug drug = drugRepository.findByName("Paracetamol");

        assertEquals(YearMonth.of(2028, 12), drug.getExpiryDate());
    }

    @Test
    public void testEmptyDrugDetails() {
        drugRequest.setName(" ");
        drugRequest.setBrand(" ");
        drugRequest.setQuantity(0);

        assertThrows(
                IllegalArgumentException.class,
                () -> drugServices.createDrug(drugRequest)
        );
    }

    @Test
    public void testDrugNameHasWhiteSpaces() {
        drugRequest.setName(" Paracetamol ");
        drugRequest.setBrand(" Emzor ");
        drugRequest.setQuantity(20);

        assertThrows(
                IllegalArgumentException.class,
                () -> drugServices.createDrug(drugRequest)
        );
    }

    @Test
    public void testAddDrugsWithSimilarNames() {
        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);
        drugServices.createDrug(drugRequest);

        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(100);

        assertThrows(
                IllegalArgumentException.class,
                () -> drugServices.createDrug(drugRequest)
        );

        assertEquals(1, drugRepository.drugCount());
    }

    @Test
    public void testTwoDrugsWithDifferentNames() {
        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);
        drugServices.createDrug(drugRequest);

        CreateDrugRequest secondDrug = new CreateDrugRequest();
        secondDrug.setName("Ibuprofen");
        secondDrug.setBrand("Fidson");
        secondDrug.setQuantity(100);

        drugServices.createDrug(secondDrug);

        assertEquals(2, drugRepository.drugCount());
    }

    @Test
    public void testCreateTwoDrugsDeleteOne() {
        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);
        drugServices.createDrug(drugRequest);

        CreateDrugRequest secondDrug = new CreateDrugRequest();
        secondDrug.setName("Ibuprofen");
        secondDrug.setBrand("Fidson");
        secondDrug.setQuantity(100);

        drugServices.createDrug(secondDrug);

        DeleteDrugRequest deleteRequest = new DeleteDrugRequest();
        deleteRequest.setName("Ibuprofen");

        drugServices.deleteDrug(deleteRequest);

        assertEquals(1, drugRepository.drugCount());
    }

    @Test
    public void testCreateTwoDrugsDeleteAll() {
        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);

        drugServices.createDrug(drugRequest);

        CreateDrugRequest secondDrug = new CreateDrugRequest();
        secondDrug.setName("Ibuprofen");
        secondDrug.setBrand("Fidson");
        secondDrug.setQuantity(100);

        drugServices.createDrug(secondDrug);

        drugServices.deleteDrugs();

        assertEquals(0, drugRepository.drugCount());
    }

    @Test
    public void testDrugCanBeUpdated() {

        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);

        drugServices.createDrug(drugRequest);

        UpdateDrugRequest updateRequest = new UpdateDrugRequest();
        updateRequest.setName("Paracetamol");
        updateRequest.setNewName("Panadol");
        updateRequest.setNewBrand("GSK");
        updateRequest.setNewQuantity(120);

        drugServices.updateDrug(updateRequest);

        Drug updatedDrug = drugRepository.findByName("Panadol");

        assertEquals("Panadol", updatedDrug.getName());
        assertEquals("GSK", updatedDrug.getBrand());
        assertEquals(120, updatedDrug.getQuantity());
    }
}