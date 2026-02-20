package com.pms.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pms.Dao.ProductDao;
import com.pms.Model.Item;


@Service
public class ItemService {
	
	@Autowired
	public ProductDao productdao;

	public Object getItemsByProductId(int id) {
		
		List<Item> list=productdao.getItemsByProductId();
		for(Item kk : list) {
			if(kk.getId()==id) {
				return list;
			}
			else {
				return null;
			}
		}
		return null;
		
		
		
		
        
    }
}
