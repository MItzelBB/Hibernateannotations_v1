package org.modelo.uno;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;

/*
 * ejemplo: crear una tabla 
 * 
 * bitacora 
 * id number (10) not null,
 * nombre varchar2 (35) not null,
 * version float (3) not null,
 * fecha date,
 * comentario varchar2 (55) not null,
 */

@Entity
public class Bitacora {
	private int id;
	private String nombre;
	private float version;
	private Date fecha;
	private String comentario;

	@Id
	@Column(name = "ID", nullable = false)
	@GeneratedValue

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public float getVersion() {
		return version;
	}

	public void setVersion(float version) {
		this.version = version;
	}

	public Date getFecha() {
		return fecha;
	}

	public void setFecha(Date fecha) {
		this.fecha = fecha;
	}

	@Column(columnDefinition = "VARCHAR2 (55)")
	public String getComentario() {
		return comentario;
	}

	public void setComentario(String comentario) {
		this.comentario = comentario;
	}

}
