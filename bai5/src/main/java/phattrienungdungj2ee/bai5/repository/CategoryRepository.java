package phattrienungdungj2ee.bai5.repository;
import phattrienungdungj2ee.bai5.model.Category;   // 👈 thêm dòng này
import org.springframework.data.jpa.repository.JpaRepository;
public interface CategoryRepository extends JpaRepository<Category, Integer>{
}
