package com.ecommerce.tester;

import org.hibernate.*;

import com.ecommerce.dao.ProductDao;
import com.ecommerce.dao.ProductDaoImpl;
import com.ecommerce.entities.Category;
import com.ecommerce.entities.Product;

import static com.ecommerce.utils.HibernateUtils.getSessionFactory;

import java.time.LocalDate;
import java.util.Scanner;

public class AddNewProduct {

	public static void main(String[] args) {
		// get SF
		try (Scanner sc=new Scanner(System.in);
				SessionFactory sf = getSessionFactory()) {
			//create  dao instance
			ProductDao productDao=new ProductDaoImpl();
			System.out.println("Enter product details -  name,  description,  manufactureDate,  price,  quantity,	 category");
			//create Product instance
			Product product=new Product(sc.next(), sc.next(), LocalDate.parse(sc.next()), sc.nextDouble(), sc.nextInt(), Category.valueOf(sc.next().toUpperCase()));
			//call dao's method
			System.out.println(productDao.addNewProduct(product));
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

}
