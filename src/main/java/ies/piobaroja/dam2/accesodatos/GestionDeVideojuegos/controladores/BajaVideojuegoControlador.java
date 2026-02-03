package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.Modelo.Videojuego;
import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.dao.DAOVideojuegos;

@Controller
public class BajaVideojuegoControlador {
	private DAOVideojuegos dao;

	public BajaVideojuegoControlador(DAOVideojuegos dao) {
		this.dao = dao;

	}

	@GetMapping("/videojuego/baja")
	public String getFormBajaMensajero(Model model) {
		model.addAttribute("videojuegoForm", new Videojuego());
		System.out.println("1-" + model);
		return "BajaVideojuego";
	}

	@PostMapping("/videojuego/baja/submit")
	public String bajaVideojuego(Videojuego videojuego, Model model) {
		dao.bajaVideojuego(videojuego.getId());
		return "redirect:/videojuego/baja";
	}

}
