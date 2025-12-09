package com.ty.Movie.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.ty.Movie.service.movie;

@Controller
@RequestMapping("/user")
public class user {

	@Autowired
	private movie service;

	@GetMapping("/home")
	public String userPage(Model model) {

		model.addAttribute("movies", service.getAllMovies());
		return "user";
	}
}
