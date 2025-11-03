package org.modelo.unoamuchos;
//ejemplo_ cardinalidad uno a muchos

/*
* departamento ----------< personal
* id                       id
* nombre                   nombre
* lectura_ un departmaneto tinen mucho personal
*                                mucho peronal pertenece a un departamento
*/

import java.util.List;


import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.OneToMany;


@Entity
public class Departamento {

	private int id;
	private String nombre;
	private List<Personal> personal;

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

	@OneToMany(mappedBy = "id_Departamento_fk", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	public List<Personal> getPersonal() {
		return personal;
	}

	public void setPersonal(List<Personal> personal) {
		this.personal = personal;
	}

}
