package com.pms.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pms.Dao.ProductDao;
import com.pms.Model.Product;

@Service
public class ProductService {

	@Autowired
	private ProductDao productdao;
	
	//insert
	public String addproductService(Product product) {
		String msg=productdao.addproductDao(product);
		return msg;
	}
	
	
    //display
	public List<Product> showproductService() {
		List<Product> list=productdao.showproductDao();
		return list;
	}
	
	
    //find
	public Object findProductService(long id) {
		List<Product> product=productdao.findProductDao(id);
		
		for(Product p1:product) {
			if(p1.getId()==id) {
				return p1;
			}
		}
		
		return "product not found";
		
		
		
	}
	
	
    //delete
	public Object DeleteproductService(long id) {
		int product=productdao.DeleteproductDao(id);
		
			if(product!=0) {
				return "product deleted";
			}
			else {
		return "product not found";
			}
	}


   // update
	public String updateProductService(Product product, long id) {
		String msg=productdao.updateProductService(product,id);
		return msg;
	}
	
	
	
	
	
	

}
