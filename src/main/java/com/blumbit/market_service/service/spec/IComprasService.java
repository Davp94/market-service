package com.blumbit.market_service.service.spec;

import java.util.List;

import com.blumbit.market_service.dto.compras.AnularCompraDto;
import com.blumbit.market_service.dto.compras.CompraResponse;
import com.blumbit.market_service.dto.compras.ComprasRequest;

public interface IComprasService {

    List<CompraResponse> findAllCompras();

    CompraResponse findCompraById(Integer id);

    CompraResponse createCompra(ComprasRequest request);

    void anularCompra(Integer id, AnularCompraDto anularCompraDto);

    byte[] generateReport(Integer id);
}
