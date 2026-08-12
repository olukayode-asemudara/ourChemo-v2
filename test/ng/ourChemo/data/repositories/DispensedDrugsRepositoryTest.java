package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.DispensedDrugs;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;

import static org.junit.jupiter.api.Assertions.*;

@DataMongoTest
public class DispensedDrugsRepositoryTest {

    @Autowired
    private DispensedDrugsRepository dispensedDrugsRepository;

    @BeforeEach
    public void setUp() {
        dispensedDrugsRepository.deleteAll();
    }

    @Test
    public void testEmptyDispensedRepository(){
        assertEquals(0, dispensedDrugsRepository.count());
    }

    @Test
    public void saveDrugDispensedDrugsRepositoryCountIsOneTest() {
        dispensedDrugsRepository.save(new DispensedDrugs());
        assertEquals(1, dispensedDrugsRepository.count());
    }

    @Test
    public void saveTwoDispensedDrugsRepositoryCountIsTwoTest() {
        dispensedDrugsRepository.save(new DispensedDrugs());
        dispensedDrugsRepository.save(new DispensedDrugs());
        assertEquals(2, dispensedDrugsRepository.count());
    }

    @Test
    public void findNonExistentDispensedDrugReturnsNullTest() {
        assertNull(dispensedDrugsRepository.findById(1));
    }

    @Test
    public void saveDispensedDrugsFindByIdReturnDispensedDrug() {
        DispensedDrugs dispensedDrugs = new DispensedDrugs();
        DispensedDrugs savedDispensedDrugs = dispensedDrugsRepository.save(dispensedDrugs);
        DispensedDrugs foundDispensedDrugs = dispensedDrugsRepository.findById(savedDispensedDrugs.getId());
        assertEquals(savedDispensedDrugs, foundDispensedDrugs);
    }

    @Test
    public void deleteDispensedDrugRepositoryCountIsReducedTest() {
        DispensedDrugs first = dispensedDrugsRepository.save(new DispensedDrugs());
        dispensedDrugsRepository.save(new DispensedDrugs());
        dispensedDrugsRepository.delete(first);
        assertEquals(1, dispensedDrugsRepository.count());
    }

    @Test
    public void deleteAllDispensedDrugsRepositoryBecomesEmptyTest() {
        dispensedDrugsRepository.save(new DispensedDrugs());
        dispensedDrugsRepository.save(new DispensedDrugs());
        dispensedDrugsRepository.deleteAll();
        assertEquals(0, dispensedDrugsRepository.count());
    }

    @Test
    public void savedDispensedDrugsShouldHaveIdOneTest() {
        DispensedDrugs saved = dispensedDrugsRepository.save(new DispensedDrugs());
        assertEquals(1, saved.getId());
    }

    @Test
    public void savedDispensedDrugsShouldHaveDifferentIdsTest() {
        DispensedDrugs first = dispensedDrugsRepository.save(new DispensedDrugs());
        DispensedDrugs second = dispensedDrugsRepository.save(new DispensedDrugs());
        assertNotEquals(first.getId(), second.getId());
    }
}
