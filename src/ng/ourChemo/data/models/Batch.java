package ng.ourChemo.data.models;

import lombok.Data;
import java.time.YearMonth;

@Data
public class Batch {
    private String id;
    private Drug drug;
    private String brand;
    private YearMonth expiryDate;
    private YearMonth purchasedDate;
    private double price;
    private int quantity;
}
