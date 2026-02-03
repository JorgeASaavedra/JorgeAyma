package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.Modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class VideojuegoModelo implements Serializable {
	// ARRAYLISTS
	private ArrayList<Videojuego> lista = new ArrayList<>();
	// NO SE TOMA EN CUENTA AL MOMENTO DE EXPORTAR
	private ArrayList<Videojuego> listaFavoritos = new ArrayList<>();

	// -------------------- SINGLETON --------------------

	public VideojuegoModelo() {

	}

	private static VideojuegoModelo instancia;

	public static VideojuegoModelo getInstancia() {
		if (instancia == null) {
			instancia = new VideojuegoModelo();
		}
		return instancia;
	}

	// -------------------- CREATE --------------------
	public void altaVideojuego(Videojuego videojuegonuevo) {
		lista.add(videojuegonuevo);
		System.out.println("Videojuego añadido correctamente: " + videojuegonuevo);
	}

	// -------------------- DELETE --------------------
	public boolean bajaVideojuego(int id) {
		return lista.removeIf(v -> v.getId() == id);

	}

	// -------------------- READ --------------------
	public Videojuego buscarPorId(int id) {
		for (Videojuego v : lista) {
			if (v.getId() == id)
				return v;
		}
		return null;
	}

	public List<Videojuego> buscarPorTitulo(String titulo) {
		return lista.stream().filter(v -> v.getTitulo().toLowerCase().contains(titulo.toLowerCase()))
				.collect(Collectors.toList());
	}

	public List<Videojuego> listarTodos() {
		return new ArrayList<>(lista);
	}

	// -------------------- UPDATE --------------------
	public boolean modificarVideojuego(int id, String nuevoTitulo, String nuevoPublisher, String nuevoDeveloper,
			String nuevoGenero, Estado nuevoEstado) {
		Videojuego v = buscarPorId(id);
		if (v != null) {
			v.setTitulo(nuevoTitulo);
			v.setPublisher(nuevoPublisher);
			v.setDeveloper(nuevoDeveloper);
			v.setGenero(nuevoGenero);
			v.setDescuento(nuevoEstado);
			return true;
		}
		return false;
	}

	// ------------------MARCAR FAVORITO------------------------
	public boolean marcarFavorito(int id) {
		Videojuego v = buscarPorId(id);
		if (v != null) {
			if (!listaFavoritos.contains(v)) {
				listaFavoritos.add(v);
			}
			return true;
		}
		return false;
	}

	// ---------------------- LISTAR FAVORITOS------------------
	public List<Videojuego> listarFavoritos() {
		return new ArrayList<>(listaFavoritos);
	}

	public ArrayList<Videojuego> getLista() {
		return lista;
	}

	public void setLista(ArrayList<Videojuego> lista) {
		this.lista = lista;
	}

}
