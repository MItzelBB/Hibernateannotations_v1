package org.modelo.unoauno;

import org.hibernate.cfg.AnnotationConfiguration;
import org.hibernate.tool.hbm2ddl.SchemaExport;

public class GeneraModelo {
	public static void main(String[] args) {
		AnnotationConfiguration cfg = new AnnotationConfiguration();
		cfg.addAnnotatedClass(Ciudadano.class);
		cfg.addAnnotatedClass(CiudadanoDetalle.class);
		cfg.configure("hibernate.cfg.xml");
		new SchemaExport(cfg).create(true, true);
	}
}
