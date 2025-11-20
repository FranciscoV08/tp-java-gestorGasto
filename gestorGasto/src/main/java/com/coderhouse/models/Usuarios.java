package com.coderhouse.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity //Indica que la clase será una tabla en la base de datos.
@Table(name="usuarios") //Define el nombre exacto de la tabla.
public class Usuarios {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
 
	@Column(name =  "Nombre", nullable = false)
	private String nombre;
	@Column(name =  "Apellido", nullable = false)
	private String email;
	
	
	
	
	public Usuarios() {
		super();
		// TODO Auto-generated constructor stub
	}


	public Usuarios(String nombre, String email) {
		super();
		this.nombre = nombre;
		this.email = email;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}


	@Override
	public String toString() {
		return "Usuarios [nombre=" + nombre + ", email=" + email + "]";
	}
	
	
}
