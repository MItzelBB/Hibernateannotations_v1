package org.modelo.unoauno;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;


@Entity
public class CiudadanoDetalle {
	private int id;
	private String rfc;
	private String curp;
	private Ciudadano id_Ciudadano_fk;
	
    @Id
	@GeneratedValue
	@Column(nullable = false)
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getRfc() {
		return rfc;
	}
	public void setRfc(String rfc) {
		this.rfc = rfc;
	}
	public String getCurp() {
		return curp;
	}
	public void setCurp(String curp) {
		this.curp = curp;
	}
	
	 @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	 @JoinColumn(name = "id_Ciudadano_fk")
	 
	public Ciudadano getId_Ciudadano_fk() {
		return id_Ciudadano_fk;
	}
	public void setId_Ciudadano_fk(Ciudadano id_Ciudadano_fk) {
		this.id_Ciudadano_fk = id_Ciudadano_fk;
	}
}
