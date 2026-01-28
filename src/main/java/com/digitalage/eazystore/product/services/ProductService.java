package com.digitalage.eazystore.product.services;

import com.digitalage.eazystore.common.Response;
import com.digitalage.eazystore.product.dto.ProductDto;

import java.util.List;

public interface ProductService {

    Response<List<ProductDto>> getAllProducts();

}
