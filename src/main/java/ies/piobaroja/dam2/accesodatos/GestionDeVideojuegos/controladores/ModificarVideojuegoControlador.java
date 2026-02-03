package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.Modelo.Videojuego;
import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.dao.DAOVideojuegos;

@Controller
public class ModificarVideojuegoControlador {
	private DAOVideojuegos dao;

	public ModificarVideojuegoControlador(DAOVideojuegos dao) {
		this.dao = dao;
	}

	@GetMapping("/videojuego/modificacion")
	public String getFormModifVideojuego(Model model) {
		model.addAttribute("videojuegoForm", new Videojuego());
		System.out.println("1-" + model);
		return "ModificacionVideojuego";
	}

	@GetMapping("/videojuego/modificacion/buscar")
	public String buscarVideojuego(@RequestParam("idBuscar") int id, Model model) {
		Videojuego v = dao.consultaVideojuego(id);
		if (v != null) {
			model.addAttribute("videojuegoForm", v);
		} else {
			model.addAttribute("videojuegoForm", new Videojuego());
			model.addAttribute("mensaje", "Videojuego no encontrado");
		}
		return "ModificacionVideojuego";
	}

	@PostMapping("/videojuego/modificacion/submit")
	public String modificacionVideojuego(@ModelAttribute("videojuegoForm") Videojuego videojuego) {
		dao.modificarVideojuego(videojuego);
		return "redirect:/videojuego/modificacion";
	}

}
