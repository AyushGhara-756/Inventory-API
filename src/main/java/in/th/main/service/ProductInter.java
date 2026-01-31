package in.th.main.service;

import java.util.List;
import in.th.main.entites.Product;

public interface ProductInter {

	public Product getProduct(long id);
	public List<Product> getAll();
	public boolean addProduct(Product product);
	public boolean deleteProduct(long id);
	public boolean editProduct(long id,Product product);
}
