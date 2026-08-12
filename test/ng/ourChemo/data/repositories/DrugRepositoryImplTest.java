package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.mongodb.test.autoconfigure.DataMongoTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@DataMongoTest
public class DrugRepositoryImplTest {

    @Autowired
    private static DrugRepository drugRepository;

    @BeforeEach
    public void setUp(){
        drugRepository.deleteAll();
    }

    @Test
    public void testThatRepositoryIsEmpty(){
        assertEquals(0, drugRepository.count());
    }

    @Test
    public void testToAddDrugCountIsOne(){
        Drug drug = new Drug();
        drugRepository.save(drug);
        assertEquals(1, drugRepository.count());
    }

}
