package in.th.main.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.th.main.entites.Product;

public interface ProductRepo extends JpaRepository<Product, Long>
{
	Product findById(long id);
	Product findByName(String name);
}
