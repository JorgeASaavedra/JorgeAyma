package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.dao.DAOVideojuegos;

public class ImportarVideojuegoControlador implements ActionListener {

	private DAOVideojuegos dao;

	public ImportarVideojuegoControlador(DAOVideojuegos dao) {
		this.dao = dao;
	}

	@Override
	public void actionPerformed(ActionEvent e) {
		// TODO Auto-generated method stub
		/*
		 * String fichero = vista.getNombreFichero();
		 * 
		 * // SE VERIFICA LA SELECTION Y SE EJECUTA LOS METODOS LA CLASE
		 * -DAOVideojuegos- // ==========XML=============== if (vista.isXMLSelected()) {
		 * if (dao.importarVideojuegoXML(fichero)) {
		 * vista.mostrarOK("Importacion XML correcta");
		 * 
		 * } else { vista.mostrarError("Error al importar XML"); }
		 * 
		 * } // ============JSON=============== else if (vista.isJSONSelected()) { if
		 * (dao.importarVideojuegoJSON(fichero)) {
		 * vista.mostrarOK("Importacion con JSON correcta");
		 * 
		 * } else { vista.mostrarError("Error al intentar importar JSON"); } //
		 * ============CSV=============== } else if (vista.isCSVSelected()) { if
		 * (dao.importarVideojuegoCSV(fichero)) {
		 * vista.mostrarOK("Importacion CSV correcta"); } else {
		 * vista.mostrarError("Error al intentar importar CSV "); }
		 * 
		 * } else if (vista.isOBJSelected()) { if (dao.importarVideojuegoOBJ(fichero)) {
		 * vista.mostrarOK("Importacion OBJ correcta");
		 * 
		 * } else { vista.mostrarError("Error al intentar importar OBJ"); }
		 * 
		 * } else { // ESTA LINEA VERIFICA QUE SE SELECCIONA UN JBUTON, SINO MANDA
		 * MENSAJE DE ERROR
		 * vista.mostrarError("Debe seleccionar un formato de importacion"); }
		 */
	}

}
