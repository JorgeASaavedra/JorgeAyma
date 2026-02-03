package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.controladores;

import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.dao.DAOVideojuegos;

public class ExportarVideojuegoControlador {

	/*--PATRON SINGLETON--
	 * UNICA ISNTANCIA DE -dao-
	 * LLAMAR ATRIBUTOS DE LA CLASE -DAOVideojuegos-*/
	private DAOVideojuegos dao;

	public ExportarVideojuegoControlador(DAOVideojuegos dao) {
		this.dao = dao;
	}

	/*
	 * @Override public void actionPerformed(ActionEvent e) { // TODO Auto-generated
	 * method stub /* // SE ATRAPA EL VALOR DEL NOMBRE DEL FICHERO INGRESADO POR LA
	 * VISTA String fichero = vista.getNombreFichero();
	 * 
	 * // SE VERIFICA LA SELECTION Y SE EJECUTA LOS METODOS LA CLASE
	 * -DAOVideojuegos- // ==========XML=============== if (vista.isXMLSelected()) {
	 * if (dao.exportarVideojuegosXML(fichero)) {
	 * vista.mostrarOK("Exportación XML correcta");
	 * 
	 * } else { vista.mostrarError("Error al exportar XML"); }
	 * 
	 * } // ============JSON=============== else if (vista.isJSONSelected()) { if
	 * (dao.exportarVideojuegoJSON(fichero)) {
	 * vista.mostrarOK("Exportacion con JSON correcta");
	 * 
	 * } else { vista.mostrarError("Error al intentar exportar JSON"); }
	 * 
	 * } else if (vista.isCSVSelected()) { if (dao.exportarVideojuegoCSV(fichero)) {
	 * vista.mostrarOK("Exportacion CSV correcta"); } else {
	 * vista.mostrarError("Error al intentar exportar CSV "); }
	 * 
	 * } else if (vista.isOBJSelected()) { if (dao.exportarVideojuegoOBJ(fichero)) {
	 * vista.mostrarOK("Exportacion OBJ correcta");
	 * 
	 * } else { vista.mostrarError("Error al intentar exportar OBJ"); }
	 * 
	 * } else { //ESTA LINEA VERIFICA QUE SE SELECCIONA UN JBUTON, SINO MANDA
	 * MENSAJE DE ERROR
	 * vista.mostrarError("Debe seleccionar un formato de exportacion"); }
	 */
}
