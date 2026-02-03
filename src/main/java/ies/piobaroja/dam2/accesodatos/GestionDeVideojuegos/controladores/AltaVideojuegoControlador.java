package ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.controladores;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JOptionPane;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.Modelo.Videojuego;
import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.Modelo.VideojuegoModelo;
import ies.piobaroja.dam2.accesodatos.GestionDeVideojuegos.dao.DAOVideojuegos;

@Controller
public class AltaVideojuegoControlador {
	private DAOVideojuegos dao;

	public AltaVideojuegoControlador(DAOVideojuegos dao) {
		this.dao = dao;

	}

	@GetMapping("/videojuego/alta")
	public String getFormAltaVideojuego(Model model) {
		model.addAttribute("videojuegoForm", new Videojuego());
		System.out.println("1-" + model);
		return "AltaVideojuego";
	}

	@PostMapping("/videojuego/alta/submit")
	public String altaVideojuego(Videojuego videojuego, Model model) {
		System.out.println("2-" + model);
		dao.altaVideojuego(videojuego.getTitulo(), videojuego.getPublisher(), videojuego.getDeveloper(),
				videojuego.getGenero());
		return "redirect:/videojuego/alta";
	}

}
