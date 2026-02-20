package com.pms.Controller;


import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pms.Model.Item;
import com.pms.Model.Product;
import com.pms.Service.ItemService;
import com.pms.Service.ProductService;

@RestController
@RequestMapping("/api/product")
public class ProductController {
	
	@Autowired
	private ProductService productservice;
	
	@Autowired
	private ItemService itemservice;
	
	
	
	//inserting database
	@PostMapping("/insert")
	public String addproductController(@RequestBody Product product) {
		String msg=productservice.addproductService(product);
		
		return msg;
	}
	
	
	//showing database
	@GetMapping("/display")
	public List<Product> showproductController(){
		List<Product> list =productservice.showproductService();
		return list;
	}
	
	//finding databases
	@GetMapping("/find/{id}")
	public Object findProductController(@PathVariable("id") long id){
		Object product = productservice.findProductService(id);
		return product;
	}
	
	//deleting databases
	@DeleteMapping("delete")
	public Object DeleteproductController(@RequestParam("id") long id) {
		Object msg=productservice.DeleteproductService(id);
		return msg;
	}
	
	//updating databases
	@PutMapping("update/{id}")
	public String updateProductController(@RequestBody Product product,@PathVariable("id") long id) {
		String msg=productservice.updateProductService(product,id);
	    return msg;	
	}
	
	@GetMapping("/{id}/items")
    public List<Item> getItemsByProductId(@PathVariable int id) {
        return (List<Item>) itemservice.getItemsByProductId(id);
    }

	
	//display product asceding order
//	@GetMapping("/asc{name}")
//	publc
	

}
