package phattrienungdungj2ee.bai5.repository;
import phattrienungdungj2ee.bai5.model.Product;   // 👈 thêm dòng này
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository  extends JpaRepository<Product, Integer>{
}
