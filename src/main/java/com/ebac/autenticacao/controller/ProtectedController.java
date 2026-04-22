package com.ebac.autenticacao.controller;

import com.ebac.autenticacao.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/protected" )
public class ProtectedController {

    @Autowired
    private UserService userService;

    @GetMapping("/access")
    public ResponseEntity<?> access(@RequestParam String email) {
        if (userService.hasValidSession(email)) {
            return ResponseEntity.ok("ACESSO GARANTIDO");
        } else {
            return ResponseEntity.status(401).body("Você não fez login");
        }
    }
}