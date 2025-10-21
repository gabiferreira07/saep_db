package com.saep.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.saep.entities.Login;
import com.saep.service.LoginService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/login")
public class LoginController {

	private final LoginService loginService;

	@Autowired
	public LoginController(LoginService loginService) {
		this.loginService = loginService;
	}

	@GetMapping("/{id}")
	public ResponseEntity<Login> buscaLoginControlId(@PathVariable Long id) {
		Login login = loginService.getLoginById(id);
		if (login != null) {
			return ResponseEntity.ok(login);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@GetMapping
	public ResponseEntity<List<Login>> buscaTodosLoginControl() {
		List<Login> logins = loginService.getAllLogin();
		return ResponseEntity.ok(logins);
	}

	@PostMapping
	public ResponseEntity<Login> salvaLoginControl(@RequestBody @Valid Login login) {
		Login salvaLogin = loginService.salvarLogin(login);
		return ResponseEntity.status(HttpStatus.CREATED).body(salvaLogin);
	}

	@PutMapping("/{id}")
	public ResponseEntity<Login> alteraLoginControl(@PathVariable Long id, @RequestBody Login login) {
		Login alteraLogin = loginService.updateLogin(id, login);
		if (alteraLogin != null) {
			return ResponseEntity.ok(alteraLogin);
		} else {
			return ResponseEntity.notFound().build();
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> apagaLoginControl(@PathVariable Long id) {
		boolean apagar = loginService.deleteLogin(id);
		if (apagar) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}