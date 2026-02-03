package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.Modelo;

import java.io.Serializable;

public class Developer implements Serializable {

	private static final long serialVersionUID = 1L;

	private int id;

	private String nombre;

	private String pais;

	// ================= CONSTRUCTORES =================
	public Developer() {
		// Constructor vacío obligatorio para JPA y JAXB
	}

	public Developer(String nombre, String pais) {
		this.nombre = nombre;
		this.pais = pais;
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

	public String getPais() {
		return pais;
	}

	public void setPais(String pais) {
		this.pais = pais;
	}

	// ================= TOSTRING, EQUALS Y HASHCODE =================
	@Override
	public String toString() {
		return "Developer [id=" + id + ", nombre=" + nombre + ", pais=" + pais + "]";
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((nombre == null) ? 0 : nombre.hashCode());
		result = prime * result + ((pais == null) ? 0 : pais.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Developer other = (Developer) obj;
		if (nombre == null) {
			if (other.nombre != null)
				return false;
		} else if (!nombre.equals(other.nombre))
			return false;
		if (pais == null) {
			return other.pais == null;
		} else
			return pais.equals(other.pais);
	}
}