package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.Modelo;

import java.io.Serializable;

public class Genero implements Serializable {

	private static final long serialVersionUID = 1L;

	private int id;

	private String nombre;

	// ================= CONSTRUCTORES =================
	public Genero() {
		// Necesario para JPA y JAXB
	}

	public Genero(String nombre) {
		this.nombre = nombre;
	}

	// ================= GETTERS Y SETTERS =================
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

	// ================= TOSTRING =================
	@Override
	public String toString() {
		return "Genero [id=" + id + ", nombre=" + nombre + "]";
	}

	// ================= EQUALS & HASHCODE =================
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((nombre == null) ? 0 : nombre.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Genero other = (Genero) obj;
		if (nombre == null) {
			return other.nombre == null;
		} else
			return nombre.equals(other.nombre);
	}
}