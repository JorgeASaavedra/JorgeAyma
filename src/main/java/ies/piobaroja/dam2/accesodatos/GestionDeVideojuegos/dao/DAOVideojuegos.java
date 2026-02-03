package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.Modelo.*;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Repository
@Transactional
public class DAOVideojuegos {

	@PersistenceContext
	private EntityManager em;

	public DAOVideojuegos() {
	}

	// ======================= ALTA =======================

	public boolean altaVideojuego(String titulo, String publisher, String developer, String genero) {
		Videojuego videojuego = new Videojuego(titulo, publisher, developer, genero);
		em.persist(videojuego);
		return true;
	}

	// =======================CONSULTA=======================
	public Videojuego consultaVideojuego(int codigo) {
		Videojuego videojuego = em.find(Videojuego.class, codigo);
		return videojuego;
	}

	// ======================= BAJA =======================

	public boolean bajaVideojuego(int codigo) {
		Videojuego v = em.find(Videojuego.class, codigo);
		if (v != null) {
			em.remove(v);
			return true;
		} else {
			return false;
		}

	}

	// ======================= MODIFICAR =======================

	public boolean modificarVideojuego(Videojuego v) {
		Videojuego videojuego = em.find(Videojuego.class, v.getId());

		if (videojuego != null) {
			videojuego.setTitulo(v.getTitulo());
			videojuego.setPublisher(v.getPublisher());
			videojuego.setDeveloper(v.getDeveloper());
			videojuego.setGenero(v.getGenero());
			return true;
		} else {
			return false;

		}

	}


	// ======================= LISTAR =======================
	public List<Videojuego> listarTodos() {
		return em.createQuery("SELECT v FROM Videojuego v", Videojuego.class).getResultList();
	}

}
// =======================================APARTADO DE IMPORTACION/EXPORTACION DE
// FICHEROS=====================================================================================
/*
 * // ======================= EXPORTAR/IMPORTAR======================= // METODO
 * PARA EXPOTAR EL VIDEOJUEGO EN FORMATO -XML- public boolean
 * exportarVideojuegosXML(String fichero) { String rutaCarpeta = "ficheros/xml";
 * String rutaArchivo = rutaCarpeta + "/" + fichero + ".xml"; File carpeta = new
 * File(rutaCarpeta); File file = new File(rutaArchivo);
 * 
 * JAXBContext contexto; try { // CREA EL CONTEXTO JAXB QUE CONVIERTE UN OBJETO
 * CLASE A --XML-- contexto = JAXBContext.newInstance(VideojuegoModelo.class);
 * // CREA EL --MARSHALLER-- QUE ES NECESARIO PARA PASAR A XML Marshaller
 * marshaller = contexto.createMarshaller(); // SE INDICA EL FORMATO XML DE LOS
 * DATOS DEL OBJETO marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT,
 * true); // CONVIERTE EL OBJETO A XML Y LO GUARDA EN EL ARCHIVO FILE
 * marshaller.marshal(videojuegomodelo, file);
 * System.out.println("Archivo exportado correctamente en: " +
 * file.getAbsolutePath()); return true; } catch (JAXBException e) { // TODO
 * Auto-generated catch block e.printStackTrace(); return false; }
 * 
 * }
 * 
 * // METODO PARA IMPORTAR UN VIDEOJUEGO EN FORMATO -XML- public boolean
 * importarVideojuegoXML(String fichero) { String rutaCarpeta = "ficheros/xml";
 * String rutaArchivo = rutaCarpeta + "/" + fichero + ".xml"; File file = new
 * File(rutaArchivo);
 * 
 * if (!file.exists()) { System.out.println("El archivo no existe: " +
 * rutaArchivo); return false; }
 * 
 * try { // Imprimir el contenido del XML para depuración try (BufferedReader br
 * = new BufferedReader(new FileReader(file))) { String line;
 * System.out.println("Contenido del XML:"); while ((line = br.readLine()) !=
 * null) { System.out.println(line); } } catch (IOException e) {
 * e.printStackTrace(); }
 * 
 * // Crear contexto JAXB para VideojuegoModelo JAXBContext contexto =
 * JAXBContext.newInstance(VideojuegoModelo.class); Unmarshaller unmarshaller =
 * contexto.createUnmarshaller();
 * 
 * // Deserializar el XML y verificar el tipo del objeto Object
 * objetoDeserializado = unmarshaller.unmarshal(file);
 * System.out.println("Tipo del objeto deserializado: " +
 * objetoDeserializado.getClass().getName());
 * 
 * // Convertir a VideojuegoModelo if (!(objetoDeserializado instanceof
 * VideojuegoModelo)) { System.out.
 * println("Error: El objeto deserializado no es de tipo VideojuegoModelo");
 * return false; } // SE AÑADE AL MODELO EL VIDEOJUEGO IMPORTADO
 * videojuegomodelo = (VideojuegoModelo) objetoDeserializado;
 * 
 * // SE MUESTRAN LOS VIDEOJUEGOS IMPORTADOS
 * System.out.println("Archivo importado correctamente en: " +
 * file.getAbsolutePath());
 * 
 * return true;
 * 
 * } catch (JAXBException e) { System.out.println("Error al importar el XML: " +
 * e.getMessage()); if (e.getLinkedException() != null) {
 * System.out.println("Causa subyacente: " +
 * e.getLinkedException().getMessage()); } e.printStackTrace(); return false; }
 * }
 * 
 * // METODO PARA IMPORTAR JSON A VIDEOJUEGO public boolean
 * importarVideojuegoJSON(String fichero) { String rutaCarpeta =
 * "ficheros/json"; String rutaArchivo = rutaCarpeta + "/" + fichero + ".json";
 * File file = new File(rutaArchivo);
 * 
 * if (!file.exists()) { System.out.println("El archivo no existe: " +
 * rutaArchivo); return false; }
 * 
 * try (BufferedReader br = new BufferedReader(new FileReader(file))) { Gson
 * gson = new Gson();
 * 
 * // LEER COMO ARRAY DE VIDEOJUEGOS Videojuego[] videojuegosArray =
 * gson.fromJson(br, Videojuego[].class);
 * 
 * // Convertir a List List<Videojuego> listaImportada =
 * Arrays.asList(videojuegosArray);
 * 
 * // Añadir todos los videojuegos importados for (Videojuego v :
 * listaImportada) { videojuegomodelo.altaVideojuego(v); }
 * 
 * System.out.println("Archivo JSON importado correctamente desde: " +
 * file.getAbsolutePath()); System.out.println("Videojuegos importados: " +
 * listaImportada.size());
 * 
 * return true;
 * 
 * } catch (IOException e) {
 * System.err.println("Error al importar el archivo JSON: " + e.getMessage());
 * e.printStackTrace(); return false; } }
 * 
 * // EXPORTAR FICHERO JSON A OBJETO VIDEOJUEGO public boolean
 * exportarVideojuegoJSON(String fichero) { String rutaCarpeta =
 * "ficheros/json"; String rutaArchivo = rutaCarpeta + "/" + fichero + ".json";
 * File carpeta = new File(rutaCarpeta);
 * 
 * File file = new File(rutaArchivo);
 * 
 * try (FileWriter writer = new FileWriter(file)) { Gson gson = new
 * GsonBuilder().setPrettyPrinting().create();
 * gson.toJson(videojuegomodelo.listarTodos(), writer); // convierte la lista
 * completa a JSON
 * System.out.println("Archivo JSON exportado correctamente en: " +
 * file.getAbsolutePath()); return true; } catch (Exception e) {
 * e.printStackTrace(); return false; } }
 * 
 * // METODO PARA EXPORTAR EL VIDEOJUEGO EN FORMATO -CSV- public boolean
 * exportarVideojuegoCSV(String fichero) { String rutaCarpeta = "ficheros/csv";
 * String rutaArchivo = rutaCarpeta + "/" + fichero + ".csv"; File carpeta = new
 * File(rutaCarpeta); File file = new File(rutaArchivo);
 * 
 * try (FileWriter fw = new FileWriter(file); BufferedWriter bf = new
 * BufferedWriter(fw)) { // SE CREA EL FW Y SE LE PASA COMO PARAMETRO EL ARCHIVO
 * A ESCRIBIR bf.write("ID;Titulo;Publisher;Developer;Genero;Estado\n");
 * 
 * // SE RECORRE TODOS LOS VIDEOJUEGOS DEL MODELO for (Videojuego v :
 * videojuegomodelo.listarTodos()) { bf.write(v.getId() + ";" + v.getTitulo() +
 * ";" + v.getPublisher().getNombre() + ";" + v.getDeveloper().getNombre() + ";"
 * + v.getGenero().getNombre() + ";" + v.getDescuento()); // CREA UN RETORNO
 * bf.newLine(); } System.out.println("Archivo CSV exportado correctamente en: "
 * + file.getAbsolutePath());
 * 
 * } catch (IOException e) { // TODO Auto-generated catch block
 * e.printStackTrace(); }
 * 
 * return true; }
 * 
 * // METODO PARA IMPORTAR UN VIDEOJUEGO -CSV- public boolean
 * importarVideojuegoCSV(String fichero) { String rutaCarpeta = "ficheros/csv";
 * String rutaArchivo = rutaCarpeta + "/" + fichero + ".csv"; File file = new
 * File(rutaArchivo); if (!file.exists()) {
 * System.out.println("El archivo no existe: " + rutaArchivo); return false; }
 * 
 * try (BufferedReader br = new BufferedReader(new FileReader(file))) { // SALTO
 * DE LINEA DE CABECERA String linea = br.readLine(); // SE VERIFICA QUE EL -br-
 * LEA MIENTRAS TENGA LOS VALORES DEL VIDEOJUEGO if (linea == null ||
 * !linea.equals("ID;Titulo;Publisher;Developer;Genero;Estado")) {
 * System.out.println("Formato de CSV inválido: cabecera incorrecta"); return
 * false; }
 * 
 * // SE LEE CADA LINEA DEL ARCHIVO -CSV- while ((linea = br.readLine()) !=
 * null) { // SE CREA UN ARRAY DE STRINGS PARA GUARDAR LOS CAMPOS // SE DIVIDEN
 * A TRAVES DEL SEPARADOR -;- String[] campos = linea.split(";", -1); // -1 PARA
 * INCUIR CAMPOS VACIOS if (campos.length != 6) {
 * System.out.println("Línea inválida en el CSV: " + linea); continue; }
 * 
 * try { // SE EXTRAEN Y GUARDAN LOS VALORES DE LOS CAMPOS int id =
 * Integer.parseInt(campos[0]); String titulo = campos[1]; String
 * publisherNombre = campos[2]; String developerNombre = campos[3]; String
 * generoNombre = campos[4]; String estadoStr = campos[5];
 * 
 * // SE CONVIERTE EL STRING ESTADO EN -TIPO_ESTADO- Estado estado = null; if
 * (!estadoStr.isEmpty()) { try { estado =
 * Estado.valueOf(estadoStr.toUpperCase()); } catch (IllegalArgumentException e)
 * { System.out.println("Valor de estado inválido en la línea: " + linea);
 * continue; } }
 * 
 * // SE CREA LOS OBJETOS NECESARIOS PARA DAR DE ALTA AL VIDEOJUEGO IMPORTADO
 * Publisher publisher = new Publisher(publisherNombre, ""); Developer developer
 * = new Developer(developerNombre, ""); Genero genero = new
 * Genero(generoNombre); Videojuego videojuego = new Videojuego(titulo,
 * publisher, developer, genero); videojuego.setId(id);
 * videojuego.setDescuento(estado);
 * 
 * // SE DA DE ALTA AL VIDEOJUEGO IMPORTADO
 * videojuegomodelo.altaVideojuego(videojuego);
 * 
 * } catch (NumberFormatException e) {
 * System.out.println("Error al parsear el ID en la línea: " + linea);
 * e.printStackTrace(); } }
 * 
 * // SE MUESTRAN LOS DATOS Y LA RUTA
 * System.out.println("Archivo CSV importado correctamente desde: " +
 * file.getAbsolutePath()); for (Videojuego v : videojuegomodelo.listarTodos())
 * { System.out.println(v); }
 * 
 * return true;
 * 
 * } catch (IOException e) {
 * System.err.println("Error al importar el archivo CSV: " + e.getMessage());
 * e.printStackTrace(); return false; } }
 * 
 * // METODO PARA EXPOTAR EL VIDEOJUEGO EN FORMATO -OBJ- public boolean
 * exportarVideojuegoOBJ(String fichero) {
 * 
 * String rutaCarpeta = "ficheros/obj"; String rutaArchivo = rutaCarpeta + "/" +
 * fichero + ".obj"; File carpeta = new File(rutaCarpeta); File file = new
 * File(rutaArchivo);
 * 
 * try { // SE CREA UN --OOS-- Y SE LE PASA COMO PARAMETRO EL ARCHIVO DONDE SE
 * EXPORTARA ObjectOutputStream oos = new ObjectOutputStream(new
 * FileOutputStream(file)); // SE COMBIERTE EL VIDEOJUEGO A OBJ
 * oos.writeObject(videojuegomodelo); oos.close();
 * System.out.println("Archivo OBJ exportado correctamente en: " +
 * file.getAbsolutePath());
 * 
 * } catch (FileNotFoundException e) { // TODO Auto-generated catch block
 * e.printStackTrace(); } catch (IOException e) { // TODO Auto-generated catch
 * block e.printStackTrace(); }
 * 
 * return true; }
 * 
 * // ======================= IMPORTAR OBJ ======================= public
 * boolean importarVideojuegoOBJ(String fichero) { String rutaArchivo =
 * "ficheros/obj/" + fichero + ".obj"; File file = new File(rutaArchivo);
 * 
 * if (!file.exists()) { System.out.println("El archivo no existe: " +
 * rutaArchivo); return false; }
 * 
 * try (ObjectInputStream ois = new ObjectInputStream(new
 * FileInputStream(file))) {
 * 
 * Object objeto = ois.readObject();
 * 
 * if (!(objeto instanceof VideojuegoModelo)) {
 * System.out.println("Error: El archivo no contiene un VideojuegoModelo válido"
 * ); return false; }
 * 
 * VideojuegoModelo modeloImportado = (VideojuegoModelo) objeto;
 * EntityTransaction tx = em.getTransaction();
 * 
 * try { tx.begin();
 * 
 * for (Videojuego v : modeloImportado.listarTodos()) { // Reutilizamos la
 * lógica inteligente para no duplicar Publisher p =
 * buscarOCrearPublisher(v.getPublisher().getNombre(),
 * v.getPublisher().getPais()); Developer d =
 * buscarOCrearDeveloper(v.getDeveloper().getNombre(),
 * v.getDeveloper().getPais()); Genero g =
 * buscarOCrearGenero(v.getGenero().getNombre());
 * 
 * Videojuego nuevo = new Videojuego(v.getTitulo(), p, d, g);
 * nuevo.setDescuento(v.getDescuento()); // Si tienes físico/digital en el
 * futuro, aquí lo detectarías con instanceof
 * 
 * em.persist(nuevo); }
 * 
 * tx.commit(); System.out.println( "OBJ importado correctamente: " +
 * modeloImportado.listarTodos().size() + " videojuegos"); return true;
 * 
 * } catch (Exception e) { if (tx.isActive()) tx.rollback();
 * e.printStackTrace(); return false; }
 * 
 * } catch (IOException | ClassNotFoundException e) {
 * System.out.println("Error al leer el archivo OBJ: " + e.getMessage());
 * e.printStackTrace(); return false; } }
 * 
 * // ======================= CERRAR ======================= public void
 * cerrar() { if (em != null && em.isOpen()) em.close(); }
 */
