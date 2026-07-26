package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DrugRepositoryImplTest {

    private static DrugRepository drugRepository;

    @BeforeEach
    public void setUp(){
        drugRepository = new DrugRepositoryImpl();
        drugRepository.deleteAll();
    }

    @Test
    public void testThatRepositoryIsEmpty(){
        assertEquals(0, drugRepository.drugCount());
    }

    @Test
    public void testToAddDrugCountIsOne(){
        Drug drug = new Drug();
        drugRepository.saveDrug(drug);
        assertEquals(1, drugRepository.drugCount());
    }

}
