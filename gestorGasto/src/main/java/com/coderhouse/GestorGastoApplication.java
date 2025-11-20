package com.coderhouse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.coderhouse.dao.DaoFactory;
import com.coderhouse.models.Usuarios;

@SpringBootApplication
public class GestorGastoApplication implements CommandLineRunner{
	
	@Autowired
	private DaoFactory dao; //inicializa dao factori para utilizarlo

	public static void main(String[] args) {
		SpringApplication.run(GestorGastoApplication.class, args);
	}
	@Override
	public void run(String... args) throws Exception {
	    // 
		
		//Agregamos valores a nuestro model user 
		Usuarios user1 = new Usuarios("francisco", "francisco@gmail.com");
		
		//persistir 
		dao.persistirUser(user1);
		
		
	}
}
