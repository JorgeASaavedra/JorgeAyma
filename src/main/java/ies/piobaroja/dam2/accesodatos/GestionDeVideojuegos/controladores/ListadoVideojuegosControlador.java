package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.controladores;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.Modelo.Videojuego;
import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.dao.DAOVideojuegos;

@Controller
public class ListadoVideojuegosControlador {
	
	private DAOVideojuegos dao;

	public ListadoVideojuegosControlador(DAOVideojuegos dao) {
		this.dao = dao;
	}

	@GetMapping("/videojuego/listado")
	public String listarVideojuegos(Model model) {
		List<Videojuego> lista = dao.listarTodos();
		model.addAttribute("listaVideojuegos", lista);
		return "ListadoVideojuegos";
	}
}
