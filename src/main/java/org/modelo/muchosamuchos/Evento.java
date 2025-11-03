package org.modelo.muchosamuchos;
/*
 * la cardinalidad muchos a muchos
 * encargado --------|-< ENC >-|-----------------evento
 * id_enc                id_enc                 id_eve
 * nombre                id_eve                  nombre
 *  lectur_ muchos encargados tienen muchos eventos 
 *           muchos eventos tienen muchos encargados
 */

import java.util.List;
import java.util.ArrayList;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

@Entity
public class Evento {
	

	private int id_eve;
	private String nombre;
	private List<Encargado> encargados = new ArrayList<Encargado>();
	
	
	@Id
	@GeneratedValue
	@Column(nullable = false)
	
	public int getId_eve() {
		return id_eve;
	}
	public void setId_eve(int id_eve) {
		this.id_eve = id_eve;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	
	@ManyToMany
	@JoinTable(name = "EncEve", joinColumns = { @JoinColumn(name = "id_eve") }, inverseJoinColumns = {
			@JoinColumn(name = "id_enc") })
	
	public List<Encargado> getEncargados() {
		return encargados;
	}
	public void setEncargados(List<Encargado> encargados) {
		this.encargados = encargados;
	}
	
}
