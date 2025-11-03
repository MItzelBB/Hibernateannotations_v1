package org.modelo.unoauno;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToOne;

/*
 * ejemplo: cardinalidad uno a uno
 * 
 * ciudadno ____________   ciudadanodetalle
 * id       number         id
 * nombre   varchar2       rfc
 * apepat   varchar2       curp
 * apemat   varchar2       id_ciudadano_fk
 * 
 */

@Entity
public class Ciudadano {

	private int id;
	private String nombre;
	private String apepat;
	private String apemat;
	private CiudadanoDetalle detalle;

	@Id
	@Column(nullable = false)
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

	public String getApepat() {
		return apepat;
	}

	public void setApepat(String apepat) {
		this.apepat = apepat;
	}



	public String getApemat() {
		return apemat;
	}

	public void setApemat(String apemat) {
		this.apemat = apemat;
	}

	// Relación UNO A UNO (bidireccional)
	@OneToOne(mappedBy = "id_Ciudadano_fk")
	public CiudadanoDetalle getDetalle() {
		return detalle;
	}

	public void setDetalle(CiudadanoDetalle detalle) {
		this.detalle = detalle;
	}
}
