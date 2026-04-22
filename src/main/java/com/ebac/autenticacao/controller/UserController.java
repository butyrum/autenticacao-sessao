package com.ebac.autenticacao.controller;

import com.ebac.autenticacao.model.User;
import com.ebac.autenticacao.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users" )
public class UserController {

    @Autowired
    private UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestParam String email,
                                      @RequestParam String password,
                                      @RequestParam String name) {
        try {
            User user = userService.register(email, password, name);
            return ResponseEntity.ok("Usuário registrado: " + user.getEmail());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestParam String email,
                                   @RequestParam String password) {
        try {
            User user = userService.login(email, password);
            return ResponseEntity.ok("Login bem-sucedido! Sessão ativa por 1 minuto.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
