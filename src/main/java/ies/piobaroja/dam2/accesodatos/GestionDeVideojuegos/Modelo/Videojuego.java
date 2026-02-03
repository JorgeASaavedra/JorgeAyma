package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.Modelo;

import java.io.Serializable;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "t_videojuegos")
public class Videojuego implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "id")
	private int id;

	@Column(name = "titulo")
	private String titulo;

	@Column(name = "publisher")
	private String publisher;
	
	@Column(name = "developer")
	private String developer;
	
	@Column(name = "genero")
	private String genero;

	private Estado descuento = Estado.NORMAL;

	// ================= CONSTRUCTORES =================
	public Videojuego() {

	}

	public Videojuego(String titulo, String publisher, String developer, String genero) {
		this.titulo = titulo;
		this.publisher = publisher;
		this.developer = developer;
		this.genero = genero;
		this.descuento = Estado.NORMAL;
	}

	// ================= GETTERS Y SETTERS =================
	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitulo() {
		return titulo;
	}

	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}

	public String getPublisher() {
		return publisher;
	}

	public void setPublisher(String publisher) {
		this.publisher = publisher;
	}

	public String getDeveloper() {
		return developer;
	}

	public void setDeveloper(String developer) {
		this.developer = developer;
	}

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public Estado getDescuento() {
		return descuento;
	}

	public void setDescuento(Estado descuento) {
		this.descuento = descuento;
	}

	@Override
	public String toString() {
		return "Videojuego [id=" + id + ", titulo=" + titulo + ", publisher=" + publisher + ", developer=" + developer
				+ ", genero=" + genero + ", descuento=" + descuento + "]";
	}
}