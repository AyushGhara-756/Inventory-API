package in.th.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.th.main.entites.Product;
import in.th.main.repository.ProductRepo;

@Service
public class ProductService implements ProductInter{

	@Autowired
	private ProductRepo repo;
	
	@Override
	public Product getProduct(long id) {
		return repo.findById(id);
	}

	@Override
	public List<Product> getAll() {
		return repo.findAll();
	}

	@Override
	public boolean addProduct(Product product) {
		try {
			if (repo.findByName(product.getName())!=null) {
				throw new IllegalArgumentException("Product with the given name already exist.");
			} else {
				repo.save(product);
				return true;
				
			}
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
	}

	@Override
	public boolean deleteProduct(long id) {
		try {
			repo.deleteById(id);
			return true;
		} catch (Exception e) {
			e.printStackTrace();
			return false;
		}
		
	}

	@Override
	public boolean editProduct(long id, Product product) {
		Product oldProduct = repo.findById(id);
		if (oldProduct!=null) {
			oldProduct.setQuantity(product.getQuantity());
			if(!product.getName().isBlank()) {
				oldProduct.setName(product.getName());
			}
			repo.save(oldProduct);
			return true;
		} else {
			return false;
		}
	}

}
