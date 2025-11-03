package org.modelo.llavecompuesta;

import java.io.Serializable;

import javax.persistence.Embeddable;


//serializable: 
@SuppressWarnings("serial")
@Embeddable //permite integrar la clase en otras clases
public class LlaveCompuesta implements Serializable{
	
	private int id_pk1;
	private int id_pk2;
	
	//constructor
	//nos va a dayudar la la primary key
	
	public LlaveCompuesta(int id_pk1, int id_pk2) {
		super();
		this.id_pk1 = id_pk1;
		this.id_pk2 = id_pk2;
	}

	
	//getters and setters

	public int getId_pk1() {
		return id_pk1;
	}


	public void setId_pk1(int id_pk1) {
		this.id_pk1 = id_pk1;
	}


	public int getId_pk2() {
		return id_pk2;
	}


	public void setId_pk2(int id_pk2) {
		this.id_pk2 = id_pk2;
	}
	
	
}
