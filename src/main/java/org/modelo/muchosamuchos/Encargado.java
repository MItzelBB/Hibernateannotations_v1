package org.modelo.muchosamuchos;
/*
 * la cardinalidad muchos a muchos
 * encargado --------|-< ENC >-|-----------------evento
 * id_enc                id_enc                 id_eve
 * nombre                id_eve                  nombre
 *  lectur_ muchos encargados tienen muchos eventos 
 *           muchos eventos tienen muchos encargados
 */
import java.util.ArrayList;
import java.util.List;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;

@Entity
public class Encargado {
	
	private int id_enc;
	private String nombre;
	private List<Evento> eventos = new ArrayList<Evento>();

	
	@Id
	@Column(nullable = false)
	@GeneratedValue
	public int getId_enc() {
		return id_enc;
	}

	public void setId_enc(int id_enc) {
		this.id_enc = id_enc;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@ManyToMany
	@JoinTable(name = "EncEve", joinColumns = { @JoinColumn(name = "id_enc") }, inverseJoinColumns = {
			@JoinColumn(name = "id_eve") })

	public List<Evento> getEventos() {
		return eventos;
	}

	public void setEventos(List<Evento> eventos) {
		this.eventos = eventos;
	}


}
