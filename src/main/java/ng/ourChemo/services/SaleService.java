package ng.ourChemo.services;

import ng.ourChemo.dtos.requests.CreateSaleRequest;
import ng.ourChemo.dtos.responses.SaleResponse;

import java.util.List;

public interface SaleService {
    SaleResponse createSale(CreateSaleRequest request);

    List<SaleResponse> getAllSales();

    SaleResponse getSaleById(long saleId);
}
