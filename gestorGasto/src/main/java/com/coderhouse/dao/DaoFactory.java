package com.coderhouse.dao;

import org.springframework.stereotype.Service;
import com.coderhouse.models.Gastos;
import com.coderhouse.models.Usuarios;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

@Service
public class DaoFactory {

	
	@PersistenceContext
	private EntityManager em; //es EL OBJETO PRINCIPAL de JPA. sirve para guardar en la db 
	
	
	//METODOS 
	@Transactional
	public void persistirUser(Usuarios usuario) {
		em.persist(usuario); //persiste el usuario
	}
	@Transactional
	public void persistirGasto(Gastos gasto) {
		em.persist(gasto);
	}
}
