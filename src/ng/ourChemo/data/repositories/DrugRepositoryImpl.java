package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;

import java.util.ArrayList;
import java.util.List;

public class DrugRepositoryImpl  implements DrugRepository{

    private static List<Drug> drugs = new ArrayList<>();
    private static long count;

    @Override
    public void saveDrug(Drug drug) {
        drug.setId(++count);
        drugs.add(drug);
    }

    @Override
    public void deleteAll(){
        drugs.clear();
    }

    @Override
    public long drugCount(){
        return drugs.size();
    }
}
