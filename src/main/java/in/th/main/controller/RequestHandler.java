package in.th.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import in.th.main.entites.Product;
import in.th.main.entites.User;
import in.th.main.service.ProductService;
import in.th.main.service.UserService;
import jakarta.servlet.http.HttpSession;

@CrossOrigin(origins = "http://127.0.0.1:5500", allowCredentials = "true")
@RestController
public class RequestHandler {

	@Autowired
	private UserService userService;
	
	@Autowired
	private ProductService productService;
	
	//------------------ USER LOGIN PART ----------------------------------------------------------------
	
	@PostMapping("/login")
	public ResponseEntity<String> login(@RequestBody User user){
		User validUser = userService.login(user.getEmail(), user.getPassword());
		if(validUser!=null) {
			return ResponseEntity.ok(validUser.getName());
		}
		else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/register")
	public ResponseEntity<String> register(@RequestBody User user){
		boolean status = userService.register(user);
		if(status) {
			return ResponseEntity.ok("Registration Succesful");
		}
		else {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Some error occured");
		}
	}
	
	@PostMapping("/logout")
	public ResponseEntity<String> logout(HttpSession session) {
		session.invalidate();
		return ResponseEntity.ok("Logout Successful");
	}
	
	//---------------------------------------------------------------------------------------------------
	
	//------------------- PRODUCT HANDLING PART ---------------------------------------------------------
	
	@GetMapping("/product")
	public ResponseEntity<List<Product>> getProduct(){
		List<Product> products = productService.getAll();
		if (!products.isEmpty()) {
			return ResponseEntity.ok(products);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@PostMapping("/product")
	public ResponseEntity<String> add(@RequestBody Product product){
		boolean status = productService.addProduct(product);
		if(status) {
			return ResponseEntity.ok("Product Added successfully");
		}
		else {
			return ResponseEntity.status(HttpStatus.CONFLICT).body("The Product already exists");
		}
	}
	
	@PutMapping("/product/{id}")
	public ResponseEntity<String> edit(@PathVariable long id, @RequestBody Product newproduct){
		boolean status = productService.editProduct(id, newproduct);
		if(status) {
			return ResponseEntity.ok("Product updated successfully");
		}
		else {
			return ResponseEntity.notFound().build() ;
		}
	}
	
	@DeleteMapping("/product/{id}")
	public ResponseEntity<String> delete(@PathVariable long id){
		boolean status = productService.deleteProduct(id);
		if (status) {
			return ResponseEntity.ok("Product removed successfully");
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}
