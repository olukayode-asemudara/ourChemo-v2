package ng.ourChemo.data.repositories;

import ng.ourChemo.data.models.Sale;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class InMemorySaleRepository implements SaleRepository {
    private final List<Sale> sales = new ArrayList<>();
    private long nextId = 0;

    @Override
    public Sale save(Sale sale) {
        List<ng.ourChemo.data.models.SaleItem> copiedItems = sale.getItems() == null
                ? new ArrayList<>()
                : new ArrayList<>(sale.getItems());
        sale.setItems(copiedItems);

        if (sale.getId() == 0) {
            sale.setId(++nextId);
            sales.add(sale);
            return sale;
        }
        for (int i = 0; i < sales.size(); i++) {
            if (sales.get(i).getId() == sale.getId()) {
                sales.set(i, sale);
                return sale;
            }
        }
        sales.add(sale);
        return sale;
    }

    @Override
    public Optional<Sale> findById(long id) {
        return sales.stream()
                .filter(sale -> sale.getId() == id)
                .findFirst();
    }

    @Override
    public List<Sale> findAll() {
        return new ArrayList<>(sales);
    }

    @Override
    public long count() {
        return sales.size();
    }

    @Override
    public void deleteAll() {
        sales.clear();
        nextId = 0;
    }
}
