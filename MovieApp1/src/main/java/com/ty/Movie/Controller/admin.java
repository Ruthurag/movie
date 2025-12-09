package com.ty.Movie.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.ty.Movie.service.movie;

@Controller
@RequestMapping("/admin")
public class admin {

	@Autowired
	private movie service;

	@GetMapping("/dashboard")
	public String adminPage(Model model) {

		model.addAttribute("movie", new movie());
		model.addAttribute("movies", service.getAllMovies());

		return "admin";
	}

	@PostMapping("/add")
	public String add(movie m) {

		service.saveMovie(m);
		return "redirect:/admin/dashboard";
	}

	@GetMapping("/delete/{id}")
	public String delete(@PathVariable Long id) {

		service.deleteMovie(id);
		return "redirect:/admin/dashboard";
	}

}
