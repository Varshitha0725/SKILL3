
package com.klu.jpademo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;

import com.klu.jpademo.entity.Product;
@SpringBootApplication
public class Hql3Application {

    public static void main(String[] args) {
        SpringApplication.run(Hql3Application.class, args);
    }

    @Bean
    CommandLineRunner runner(ProductRepository repo){
        return args -> {

            repo.save(new Product("Laptop","Electronics",50000,10));
            repo.save(new Product("Mobile","Electronics",20000,15));
            repo.save(new Product("Shoes","Fashion",3000,25));
            repo.save(new Product("Watch","Accessories",4000,8));
            repo.save(new Product("Bag","Fashion",1500,20));
            repo.save(new Product("Headphones","Electronics",2500,12));
            repo.save(new Product("Keyboard","Electronics",1200,30));

            System.out.println("Products inserted successfully");
        };
    }
}