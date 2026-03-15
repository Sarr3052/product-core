package sn.isi.l3gl.core.service;

import sn.isi.l3gl.core.dto.ProductDTO;
import java.util.List;

public interface ProductService {
    ProductDTO createProduct(ProductDTO productDTO);
    List<ProductDTO> listProducts();
    ProductDTO updateQuantity(Long id, Integer quantity);
    long countLowStockProducts(Integer threshold);
}
