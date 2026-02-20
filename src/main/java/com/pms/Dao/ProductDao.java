package com.pms.Dao;



import java.util.List;

import org.hibernate.Criteria;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pms.Model.Item;
import com.pms.Model.Product;
@Repository
public class ProductDao {

	@Autowired
	private SessionFactory sessionFactory;
	//insert	
	public String addproductDao(Product product) {
		Session ss=null;
		try {
		ss =sessionFactory.openSession();
		ss.save(product);
		ss.beginTransaction().commit();
		return "product added sucessfully complete";
		}catch(Exception e) {
			e.printStackTrace();
			return "something went wrong";
		}
		finally {
			if(ss!=null) {
				ss.close(); 
			}
		}
	}
	

	//display
	public List<Product> showproductDao() {
		Session ss =sessionFactory.openSession();
		Criteria cc =ss.createCriteria(Product.class);
		List<Product> list=cc.list();
		return list;
	}
	
	//find
	public List<Product> findProductDao(Long id) {
	Session ss= sessionFactory.openSession();
	Criteria cc= ss.createCriteria(Product.class);
	List<Product> list=cc.list();
	return list;
	//Product product=ss.load(Product.class,id);
	
}

	
	//delete
	public int DeleteproductDao(Long id) {
		Session ss= sessionFactory.openSession();
	Product pp= ss.get(Product.class, id);
		if(pp!=null) {
			ss.delete(pp);
			ss.beginTransaction().commit(); 	
			return 1;
		}
		else {
			return 0;
		}
	}

   // update
	public String updateProductService(Product product, long id) {
		Session ss= sessionFactory.openSession();
		Product pp= ss.get(Product.class, id);
		if(pp!=null) {
//			pp.setProductId(product.getProductId());
//			pp.setProductName(product.getProductName());
//			pp.setProductqty(product.getProductqty());
//			pp.setProductprice(product.getProductprice());
			
//          pp.setId(product.getId());
			pp.setProductName(product.getProductName());
			pp.setCreatedBy(product.getCreatedBy());
			pp.setCreatedOn(product.getCreatedOn());
			pp.setModifiedBy(product.getModifiedBy());
			pp.setModifiedOn(product.getModifiedOn());
			ss.beginTransaction().commit();
			return "updated product";
		}
		return "product not Found";
	}


	public List<Item> getItemsByProductId() {
		Session ss=null;
		ss=sessionFactory.openSession();
		List<Item> item=ss.createCriteria(Item.class).list();
		ss.beginTransaction().commit();
		return item;
	}
	
	
	
	
	


	
	

}
