package com.digitalage.eazystore.product.services;

import com.digitalage.eazystore.common.Response;
import com.digitalage.eazystore.product.dto.ProductDto;
import com.digitalage.eazystore.product.entity.Product;
import com.digitalage.eazystore.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
@Slf4j
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    @Override
    public Response<List<ProductDto>> getAllProducts() {
        List<Product> products = productRepository.findAll();
        List<ProductDto> productDtos = products.stream()
                .map(product -> modelMapper.map(product, ProductDto.class))
                .toList();

        return Response.<List<ProductDto>>builder()
                .message("Retrieve all Products successfuly")
                .status(200)
                .data(productDtos)
                .build();
    }
}
