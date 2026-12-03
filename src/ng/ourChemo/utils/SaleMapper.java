package ng.ourChemo.utils;

import ng.ourChemo.data.models.Sale;
import ng.ourChemo.data.models.SaleItem;
import ng.ourChemo.dtos.responses.SaleItemResponse;
import ng.ourChemo.dtos.responses.SaleResponse;

import java.util.List;

public class SaleMapper {

    public static SaleItemResponse mapSaleItemResponse(SaleItem item) {
        return new SaleItemResponse(
                item.getMedicineId(),
                item.getBrandName(),
                item.getGenericName(),
                item.getStrength(),
                item.getDosageForm(),
                item.getQuantity(),
                item.getUnitPriceAtSale(),
                item.getLineTotal()
        );
    }

    public static SaleResponse mapSaleResponse(Sale sale) {
        List<SaleItemResponse> itemResponses = sale.getItems().stream()
                .map(SaleMapper::mapSaleItemResponse)
                .toList();
        return new SaleResponse(
                sale.getId(),
                sale.getSaleDateTime(),
                sale.getProcessedByUsername(),
                sale.getProcessedByName(),
                itemResponses,
                sale.getTotalAmount()
        );
    }
}
