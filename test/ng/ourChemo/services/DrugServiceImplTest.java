package ng.ourChemo.services;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.repositories.DrugRepository;
import ng.ourChemo.dtos.requests.CreateDrugRequest;
import ng.ourChemo.dtos.requests.DeleteDrugRequest;
import ng.ourChemo.dtos.requests.UpdateDrugRequest;
import ng.ourChemo.dtos.responses.CreateDrugResponse;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;

import java.time.YearMonth;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class DrugServiceImplTest {

    @Autowired
    private DrugRepository drugRepository;
    private CreateDrugRequest drugRequest;
    private ChemistService chemistService;

    @BeforeEach
    public void setUp() {
        drugRequest = new CreateDrugRequest();
        chemistService = new ChemistServiceImpl();
        drugRepository.deleteAll();
    }

    @Test
    public void testThatICanCreateDrug() {
        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);

        CreateDrugResponse response = chemistService.createDrug(drugRequest);

        assertEquals(1, drugRepository.count());
    }

    @Test
    public void testDrugExpiryDateIsSaved() {
        CreateDrugRequest request = new CreateDrugRequest();
        request.setName("Paracetamol");
        request.setBrand("Emzor");
        request.setQuantity(100);
        request.setExpiryDate(YearMonth.of(2028, 12));

        chemistService.createDrug(request);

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
                () -> chemistService.createDrug(drugRequest)
        );
    }

    @Test
    public void testDrugNameHasWhiteSpaces() {
        drugRequest.setName(" Paracetamol ");
        drugRequest.setBrand(" Emzor ");
        drugRequest.setQuantity(20);

        assertThrows(
                IllegalArgumentException.class,
                () -> chemistService.createDrug(drugRequest)
        );
    }

    @Test
    public void testAddDrugsWithSimilarNames() {
        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);
        chemistService.createDrug(drugRequest);

        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(100);

        assertThrows(
                IllegalArgumentException.class,
                () -> chemistService.createDrug(drugRequest)
        );

        assertEquals(1, drugRepository.count());
    }

    @Test
    public void testTwoDrugsWithDifferentNames() {
        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);
        chemistService.createDrug(drugRequest);

        CreateDrugRequest secondDrug = new CreateDrugRequest();
        secondDrug.setName("Ibuprofen");
        secondDrug.setBrand("Fidson");
        secondDrug.setQuantity(100);

        chemistService.createDrug(secondDrug);

        assertEquals(2, drugRepository.count());
    }

    @Test
    public void testCreateTwoDrugsDeleteOne() {
        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);
        chemistService.createDrug(drugRequest);

        CreateDrugRequest secondDrug = new CreateDrugRequest();
        secondDrug.setName("Ibuprofen");
        secondDrug.setBrand("Fidson");
        secondDrug.setQuantity(100);

        chemistService.createDrug(secondDrug);

        DeleteDrugRequest deleteRequest = new DeleteDrugRequest();
        deleteRequest.setName("Ibuprofen");

        chemistService.deleteDrug(deleteRequest);

        assertEquals(1, drugRepository.count());
    }

    @Test
    public void testCreateTwoDrugsDeleteAll() {
        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);

        chemistService.createDrug(drugRequest);

        CreateDrugRequest secondDrug = new CreateDrugRequest();
        secondDrug.setName("Ibuprofen");
        secondDrug.setBrand("Fidson");
        secondDrug.setQuantity(100);

        chemistService.createDrug(secondDrug);

        chemistService.deleteDrugs();

        assertEquals(0, drugRepository.count());
    }

    @Test
    public void testDrugCanBeUpdated() {

        drugRequest.setName("Paracetamol");
        drugRequest.setBrand("Emzor");
        drugRequest.setQuantity(50);

        chemistService.createDrug(drugRequest);

        UpdateDrugRequest updateRequest = new UpdateDrugRequest();
        updateRequest.setName("Paracetamol");
        updateRequest.setNewName("Panadol");
        updateRequest.setNewBrand("GSK");
        updateRequest.setNewQuantity(120);

        chemistService.updateDrug(updateRequest);

        Drug updatedDrug = drugRepository.findByName("Panadol");

        assertEquals("Panadol", updatedDrug.getName());
        assertEquals("GSK", updatedDrug.getBrand());
        assertEquals(120, updatedDrug.getQuantity());
    }
}