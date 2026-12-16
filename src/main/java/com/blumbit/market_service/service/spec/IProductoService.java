package com.blumbit.market_service.service.spec;

import com.blumbit.market_service.common.dto.PageableRequest;
import com.blumbit.market_service.common.dto.PageableResponse;
import com.blumbit.market_service.dto.productos.ProductoFilterCriteria;
import com.blumbit.market_service.dto.productos.ProductoResponse;

public interface IProductoService {

    PageableResponse<ProductoResponse> getProductosPagination(PageableRequest<ProductoFilterCriteria> request);

    ProductoResponse findProductoById(int id);

    void deleteProducto(Integer id);

}
