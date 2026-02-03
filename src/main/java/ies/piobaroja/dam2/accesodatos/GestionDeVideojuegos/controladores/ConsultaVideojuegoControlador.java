package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.controladores;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.Modelo.Videojuego;
import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.dao.DAOVideojuegos;

//DAO UTILIZA LOS METODOS IMPLEMENTADOS EN EL MODELO
@Controller
public class ConsultaVideojuegoControlador {

	private DAOVideojuegos dao;

	public ConsultaVideojuegoControlador(DAOVideojuegos dao) {
		this.dao = dao;
	}

	@GetMapping("/videojuego/consulta")
	public String consultaVideojuego(Model model) {
		model.addAttribute("videojuegoConsultaForm", new Videojuego());

		return "ConsultaVideojuego";

	}

	@PostMapping("/videojuego/consulta/submit")
	public String resultado(Videojuego videojuego, Model model) {
		System.out.println("Codigo: " + videojuego.getId());
		return "redirect:/videojuego/consulta/" + videojuego.getId();
	}

	@GetMapping("/videojuego/consulta/{codigo}")
	public String consultaVideojuegoResultado(@PathVariable("codigo") Integer codigo, Model model) {
		model.addAttribute("codigo", codigo);
		Videojuego v = dao.consultaVideojuego(codigo);
		model.addAttribute("videojuegoConsultaForm", v == null ? new Videojuego() : v);
		return "ConsultaVideojuego";
	}

}
