package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Drug;
import ng.ourChemo.data.models.User;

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
    public void deleteDrug(Drug drug){
        drugs.remove(drug);
    }

    @Override
    public void deleteAll(){
        drugs.clear();
    }

    @Override
    public long drugCount(){
        return drugs.size();
    }

    @Override
    public Drug findByName(String drugName) {
        for (Drug drug : drugs) {
            if (drug.getName().equals(drugName)) {
                return drug;
            }
        }
        return null;
    }

    @Override
    public void updateDrug(Drug updatedDrug) {
        for (int index = 0; index < drugs.size(); index++) {
            if (drugs.get(index).getId() == updatedDrug.getId()) {
                drugs.set(index, updatedDrug);
                return;
            }
        }
    }
}
