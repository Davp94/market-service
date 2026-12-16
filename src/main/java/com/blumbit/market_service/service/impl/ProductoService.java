package com.blumbit.market_service.service.impl;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import com.blumbit.market_service.common.dto.PageableRequest;
import com.blumbit.market_service.common.dto.PageableResponse;
import com.blumbit.market_service.dto.productos.ProductoFilterCriteria;
import com.blumbit.market_service.dto.productos.ProductoResponse;
import com.blumbit.market_service.entities.Producto;
import com.blumbit.market_service.repository.CategoriaRepository;
import com.blumbit.market_service.repository.ProductoRepository;
import com.blumbit.market_service.repository.specification.ProductoSpecification;
import com.blumbit.market_service.service.spec.IProductoService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoService implements IProductoService{

    private final ProductoRepository productoRepository;
    private final CategoriaRepository categoriaRepository;

    @Override
    public PageableResponse<ProductoResponse> getProductosPagination(PageableRequest<ProductoFilterCriteria> request) {
        Sort sort = request.getSortOrder().equalsIgnoreCase("asc")
        ? Sort.by(request.getSortField()).ascending()
        : Sort.by(request.getSortField()).descending();

        int pageIndex = Math.max(request.getPageNumber() -1 , 0);  //page=0->0-10 page=1->10-20
        Pageable pageable = PageRequest.of(pageIndex, request.getPageSize(), sort);

        Specification<Producto> specification = null;
        if(request.getCriterials() != null) {
            specification = ProductoSpecification.createSpecification(request.getFilterValue(), request.getCriterials());
        }

        Page<Producto> productoPage = productoRepository.findAll(specification, pageable);

        return PageableResponse.<ProductoResponse>builder()
        .items(productoPage.getContent().stream().map((ProductoResponse::fromEntity)).toList())
        .pageNumber(productoPage.getNumber() + 1)
        .pageSize(productoPage.getSize())
        .totalElements(productoPage.getTotalElements())
        .totalPages(productoPage.getTotalPages())
        .build();
    }

    @Override
    public ProductoResponse findProductoById(int id) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findProductoById'");
    }

    @Override
    public void deleteProducto(Integer id) {
        productoRepository.deleteById(id);
    }

}
