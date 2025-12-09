package com.ty.Movie.Controller;

import java.util.Set;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class login {

	@GetMapping("/login")
	public String login() {
		return "login";
	}

	@GetMapping("/loginSuccess")
	public String redirect(Authentication auth) {

		Set<String> roles =
			AuthorityUtils.authorityListToSet(auth.getAuthorities());

		if (roles.contains("ROLE_ADMIN")) {
			return "redirect:/admin/dashboard";
		}

		return "redirect:/user/home";
	}
}
