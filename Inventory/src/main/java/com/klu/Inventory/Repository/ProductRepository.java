package com.klu.Inventory.Repository;

	import java.util.List;

	import org.springframework.data.jpa.repository.JpaRepository;

	import com.klu.Inventory.entity.Product;

	public interface ProductRepository extends JpaRepository<Product, Long> {

	    List<Product> findByCategory(String category);

	    List<Product> findByNameContainingIgnoreCase(String name);
	}
